package com.aston.orders.decorator;

import com.aston.orders.builder.OrderBuilder;
import com.aston.orders.entity.AddOn;
import com.aston.orders.entity.Customer;
import com.aston.orders.entity.Order;
import com.aston.orders.entity.Product;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DecoratorTest {

    private final Customer customer = new Customer("C1", "Иван Иванов");
    private final Product product = new Product("P1", "Samsung", 19000, List.of());

    @Test
    void basePricing_withoutAddOns_equalsProductPrice() {
        Order order = new OrderBuilder().id("O1").customer(customer).product(product).build();

        OrderPricing pricing = new BaseOrderPricing(order);

        assertEquals(19000, pricing.getPrice());
    }

    @Test
    void addOnDecorator_accumulatesPriceCorrectly() {
        Order order = new OrderBuilder().id("O2").customer(customer).product(product).build();

        OrderPricing pricing = new BaseOrderPricing(order);
        pricing = new AddOnDecorator(pricing, new AddOn("Наклейка стекла", 500));
        pricing = new AddOnDecorator(pricing, new AddOn("Гарантия на 1 год", 1000));

        assertEquals(20500, pricing.getPrice());
    }

    @Test
    void addOnDecorator_describeChainsNamesTogether() {
        Order order = new OrderBuilder().id("O3").customer(customer).product(product).build();

        OrderPricing pricing = new BaseOrderPricing(order);
        pricing = new AddOnDecorator(pricing, new AddOn("Наклейка стекла", 500));
        pricing = new AddOnDecorator(pricing, new AddOn("Гарантия на 1 год", 1000));

        assertTrue(pricing.describe().contains("Наклейка стекла"));
        assertTrue(pricing.describe().contains("Гарантия на 1 год"));
    }
}
