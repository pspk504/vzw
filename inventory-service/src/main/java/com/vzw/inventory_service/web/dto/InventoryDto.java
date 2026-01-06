package com.vzw.inventory_service.web.dto;





import com.vzw.inventory_service.domainentities.InventoryItem;
import lombok.Data;

@Data
public class InventoryDto {

    private String sku;
    private Long quantity;
    private Long reserved;
    private Long available;

    public static InventoryDto from(InventoryItem item) {
        InventoryDto dto = new InventoryDto();
        dto.sku = item.getSku();
        dto.quantity = item.getQuantity();
        dto.reserved = item.getReserved();
        dto.available = item.getAvailable();
        return dto;
    }

    // getters & setters
}
