package com.worldline.shop.pricing;

import com.worldline.shop.product.ProductType;
import java.math.BigDecimal;

public interface PricingStrategy {
    BigDecimal priceFor(ProductType productType);
}
