package com.worldline.shop.pricing;

import com.worldline.shop.product.ProductType;
import java.math.BigDecimal;
import java.util.Map;

public class ProfessionalPricingStrategy implements PricingStrategy {

    private final Map<ProductType, BigDecimal> prices;

    public ProfessionalPricingStrategy(BigDecimal annualRevenue) {
        boolean highRevenue = annualRevenue.compareTo(BigDecimal.valueOf(10_000_000)) > 0;

        prices = highRevenue
                ? Map.of(
                    ProductType.HIGH_END_PHONE, BigDecimal.valueOf(1000),
                    ProductType.MID_RANGE_PHONE, BigDecimal.valueOf(550),
                    ProductType.LAPTOP, BigDecimal.valueOf(900)
                )
                : Map.of(
                    ProductType.HIGH_END_PHONE, BigDecimal.valueOf(1150),
                    ProductType.MID_RANGE_PHONE, BigDecimal.valueOf(600),
                    ProductType.LAPTOP, BigDecimal.valueOf(1000)
                );
    }

    @Override
    public BigDecimal priceFor(ProductType productType) {
        return prices.get(productType);
    }
}
