package com.worldline.shop;

import com.worldline.shop.client.*;
import com.worldline.shop.product.*;
import com.worldline.shop.service.ShoppingCartService;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ShoppingCartServiceTest {
	private final ShoppingCartService service = new ShoppingCartService();

    @Test
    void individualClientTotal() {
        Client client = new IndividualClient("1", "Niraj", "Doe");

        BigDecimal total = service.calculateTotal(
                client,
                List.of(
                        new CartItem(ProductType.HIGH_END_PHONE, 1),
                        new CartItem(ProductType.LAPTOP, 1)
                )
        );

        assertEquals(BigDecimal.valueOf(2700), total);
    }
}