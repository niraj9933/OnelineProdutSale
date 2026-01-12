package com.worldline.shop.pricing;

import com.worldline.shop.product.ProductType;
import java.math.BigDecimal;
import java.util.Map;

public class IndividualPricingStrategy implements PricingStrategy {

    private static final Map<ProductType, BigDecimal> PRICES = Map.of(
            ProductType.HIGH_END_PHONE, BigDecimal.valueOf(1500),
            ProductType.MID_RANGE_PHONE, BigDecimal.valueOf(800),
            ProductType.LAPTOP, BigDecimal.valueOf(1200)
    );

    @Override
    public BigDecimal priceFor(ProductType productType) {
        return PRICES.get(productType);
    }
}
