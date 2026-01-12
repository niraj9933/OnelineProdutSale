package com.worldline.shop.client;

import java.math.BigDecimal;

public record ProfessionalClient(
        String id,
        String companyName,
        String vatNumber,
        String registrationNumber,
        BigDecimal annualRevenue
) implements Client {
}
