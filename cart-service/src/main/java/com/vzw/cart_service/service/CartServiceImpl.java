package com.vzw.cart_service.service;

import com.vzw.cart_service.domain.Cart;
import com.vzw.cart_service.domain.CartItem;
import com.vzw.cart_service.domain.enums.CartStatus;
import com.vzw.cart_service.exception.BusinessException;
import com.vzw.cart_service.integration.catalog.CatalogClient;
import com.vzw.cart_service.integration.catalog.CatalogProductDto;
import com.vzw.cart_service.integration.inventory.InventoryClient;
import com.vzw.cart_service.integration.order.OrderClient;
import com.vzw.cart_service.repository.CartItemRepository;
import com.vzw.cart_service.repository.CartRepository;
import com.vzw.cart_service.web.dto.AddCartItemRequest;
import com.vzw.cart_service.web.dto.CartItemDto;
import com.vzw.cart_service.web.dto.CartResponse;
import com.vzw.cart_service.web.dto.OrderResponseDto;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepo;
    private final CartItemRepository itemRepo;
    private final CatalogClient catalogClient;
    private final InventoryClient inventoryClient;
    private final OrderClient orderClient;

    public CartServiceImpl(CartRepository cartRepo,
                           CartItemRepository itemRepo,
                           CatalogClient catalogClient,
                           InventoryClient inventoryClient,
                           OrderClient orderClient) {
        this.cartRepo = cartRepo;
        this.itemRepo = itemRepo;
        this.catalogClient = catalogClient;
        this.inventoryClient = inventoryClient;
        this.orderClient = orderClient;
    }

    /**
     * Get active cart or throw exception
     */
    private Cart getActiveCart(String userEmail) {
        return cartRepo.findByUserEmailAndStatus(userEmail, CartStatus.ACTIVE)
                .orElseThrow(() -> new BusinessException("Active cart not found"));
    }

    /**
     * Add item to cart
     */
    @Override
    public CartResponse addItem(String userEmail, AddCartItemRequest req) {

        Cart cart = cartRepo.findByUserEmailAndStatus(userEmail, CartStatus.ACTIVE)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUserEmail(userEmail);
                    newCart.setStatus(CartStatus.ACTIVE);
                    return cartRepo.save(newCart);
                });

        // Validate inventory
        inventoryClient.validateStock(req.getSku(), req.getQuantity());

        // Fetch product info from catalog (variant by SKU)
        CatalogProductDto product = catalogClient.getProductBySku(req.getSku());

        CartItem item = itemRepo.findByCartIdAndSku(cart.getId(), req.getSku())
                .orElse(new CartItem());

        item.setCartId(cart.getId());
        item.setSku(req.getSku());
        item.setProductName(product.getName());
        item.setPrice(product.getPrice());
        item.setQuantity(
                item.getQuantity() == null
                        ? req.getQuantity()
                        : item.getQuantity() + req.getQuantity()
        );

        itemRepo.save(item);
        return viewCart(userEmail);
    }

    /**
     * Update quantity of cart item
     */
    @Override
    public CartResponse updateQuantity(String userEmail, String sku, int qty) {

        Cart cart = getActiveCart(userEmail);

        inventoryClient.validateStock(sku, qty);

        CartItem item = itemRepo.findByCartIdAndSku(cart.getId(), sku)
                .orElseThrow(() -> new BusinessException("Item not found"));

        item.setQuantity(qty);
        itemRepo.save(item);

        return viewCart(userEmail);
    }

    /**
     * Remove item from cart
     */
    @Override
    public CartResponse removeItem(String userEmail, String sku) {

        Cart cart = getActiveCart(userEmail);

        CartItem item = itemRepo.findByCartIdAndSku(cart.getId(), sku)
                .orElseThrow(() -> new BusinessException("Item not found"));

        itemRepo.delete(item);
        return viewCart(userEmail);
    }

    /**
     * View cart
     */
    @Override
    public CartResponse viewCart(String userEmail) {

        Cart cart = getActiveCart(userEmail);
        List<CartItem> items = itemRepo.findByCartId(cart.getId());

        return CartResponse.from(cart, items);
    }

    /**
     * Checkout cart → create order
     */
    @Override
    @Transactional
    public OrderResponseDto  checkout(String userEmail, String authorizationHeader) {

        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            throw new BusinessException("Missing or invalid Authorization header");
        }

        Cart cart = getActiveCart(userEmail);
        List<CartItem> items = itemRepo.findByCartId(cart.getId());

        if (items.isEmpty()) {
            throw new BusinessException("Cannot checkout empty cart");
        }

        // Forward FULL Authorization header to Order Service
        /*orderClient.createOrder(
                authorizationHeader,
                items.stream()
                        .map(CartItemDto::from)
                        .toList()
        );

        cart.setStatus(CartStatus.CHECKED_OUT);
        cartRepo.save(cart);*/
        OrderResponseDto orderResponse =
                orderClient.createOrder(
                        authorizationHeader,
                        items.stream().map(CartItemDto::from).toList()
                );

        cart.setStatus(CartStatus.CHECKED_OUT);
        cartRepo.save(cart);

        return orderResponse;

    }
}
