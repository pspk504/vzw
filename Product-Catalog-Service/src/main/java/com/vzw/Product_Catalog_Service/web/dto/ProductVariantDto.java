package com.vzw.Product_Catalog_Service.web.dto;





import com.vzw.Product_Catalog_Service.enums.CurrencyCode;
import com.vzw.Product_Catalog_Service.validation.ValidSku;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
@Data
public class ProductVariantDto {

    // Used for update/delete; null for new variants
    private Long id;

    @NotBlank
    @ValidSku
    private String sku;

    @NotNull
    @Positive
    private BigDecimal price;

    @Positive
    private BigDecimal discountPrice;

    @NotNull
    private CurrencyCode currency;

    @Size(max = 50)
    private String color;

    @Size(max = 50)
    private String size;

    // getters and setters
}
