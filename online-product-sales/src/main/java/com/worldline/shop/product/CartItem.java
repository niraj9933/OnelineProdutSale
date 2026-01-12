package com.worldline.shop.product;

public record CartItem(ProductType productType, int quantity) {
    public CartItem {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
    }
}
