package com.vzw.Product_Catalog_Service.validation;


import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ValidSkuValidator implements ConstraintValidator<ValidSku, String> {

    // Example rule: uppercase letters, numbers, hyphen, 4-32 chars
    private static final String SKU_PATTERN = "^[A-Z0-9-]{4,32}$";

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) return false;
        return value.matches(SKU_PATTERN);
    }
}

