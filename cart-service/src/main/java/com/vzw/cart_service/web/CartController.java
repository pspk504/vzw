package com.vzw.cart_service.web;




import com.vzw.cart_service.exception.BusinessException;
import com.vzw.cart_service.service.CartService;
import com.vzw.cart_service.web.dto.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/items")
    public CartResponse add(@Valid @RequestBody AddCartItemRequest req,
                            HttpServletRequest request) {
        return cartService.addItem(
                (String) request.getAttribute("userEmail"), req);
    }

    @PutMapping("/items/{sku}")
    public CartResponse update(@PathVariable String sku,
                               @Valid @RequestBody UpdateQuantityRequest req,
                               HttpServletRequest request) {
        return cartService.updateQuantity(
                (String) request.getAttribute("userEmail"), sku, req.getQuantity());
    }

    @DeleteMapping("/items/{sku}")
    public CartResponse remove(@PathVariable String sku,
                               HttpServletRequest request) {
        return cartService.removeItem(
                (String) request.getAttribute("userEmail"), sku);
    }

    @GetMapping
    public CartResponse view(HttpServletRequest request) {
        return cartService.viewCart(
                (String) request.getAttribute("userEmail"));
    }

    /*@PostMapping("/checkout")
    public void checkout(HttpServletRequest request,
                         @RequestHeader("Authorization") String auth) {
        cartService.checkout(
                (String) request.getAttribute("userEmail"),
                auth.substring(7));
    }*/
   /* @PostMapping("/checkout")
    public ResponseEntity<Void> checkout(
            @RequestHeader("Authorization") String authorizationHeader
    ) {
        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        if (auth == null) {
            throw new BusinessException("Unauthorized");
        }

        String userEmail = auth.getName();

        cartService.checkout(userEmail, authorizationHeader);
        return ResponseEntity.ok().build();
    }*/
    /*@PostMapping("/checkout")
    public ResponseEntity<CheckoutResponse> checkout(
            @RequestHeader("Authorization") String authorizationHeader
    ) {
        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        String userEmail = auth.getName();

        cartService.checkout(userEmail, authorizationHeader);

        return ResponseEntity.ok(
                new CheckoutResponse(
                        "Order placed successfully",
                        "CREATED"
                )
        );
    }*/
    @PostMapping("/checkout")
    public ResponseEntity<CheckoutResponse> checkout(
            @RequestHeader("Authorization") String authorizationHeader
    ) {
        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        String userEmail = auth.getName();

        OrderResponseDto order =
                cartService.checkout(userEmail, authorizationHeader);

        return ResponseEntity.ok(
                new CheckoutResponse(
                        "Order placed successfully",
                        order.getId(),
                        order.getOrderNumber(),
                        order.getStatus()
                )
        );
    }



}
