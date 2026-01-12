package com.worldline.shop.service;

import com.worldline.shop.client.*;
import com.worldline.shop.pricing.*;
import com.worldline.shop.product.CartItem;

import java.math.BigDecimal;
import java.util.List;

public class ShoppingCartService {
	public BigDecimal calculateTotal(Client client, List<CartItem> items) {
        PricingStrategy pricingStrategy = resolveStrategy(client);

        return items.stream()
                .map(item -> pricingStrategy.priceFor(item.productType())
                        .multiply(BigDecimal.valueOf(item.quantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private PricingStrategy resolveStrategy(Client client) {
        if (client instanceof IndividualClient) {
            return new IndividualPricingStrategy();
        }
        if (client instanceof ProfessionalClient pc) {
            return new ProfessionalPricingStrategy(pc.annualRevenue());
        }
        throw new IllegalArgumentException("Unsupported client type");
    }
}
