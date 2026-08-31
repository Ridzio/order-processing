package com.aston.orders.builder;

import com.aston.orders.entity.AddOn;
import com.aston.orders.entity.Customer;
import com.aston.orders.entity.Order;
import com.aston.orders.entity.Product;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BuilderTest {

    private final Customer customer = new Customer("C1", "Иван Иванов");
    private final Product product = new Product("P1", "Samsung", 19000, List.of(
            new AddOn("Наклейка стекла", 500)
    ));

    @Test
    void build_createsOrderWithSelectedAddOns() {
        Order order = new OrderBuilder()
                .id("ORD-1")
                .customer(customer)
                .product(product)
                .addAddOn(new AddOn("Наклейка стекла", 500))
                .addAddOn(new AddOn("Гарантия на 1 год", 1000))
                .build();

        assertEquals("ORD-1", order.getId());
        assertEquals(product, order.getProduct());
        assertEquals(2, order.getSelectedAddOns().size());
    }

    @Test
    void build_withoutAddOns_returnsEmptyList() {
        Order order = new OrderBuilder()
                .id("ORD-2")
                .customer(customer)
                .product(product)
                .build();

        assertTrue(order.getSelectedAddOns().isEmpty());
    }

    @Test
    void build_withoutProduct_throwsException() {
        OrderBuilder builder = new OrderBuilder()
                .id("ORD-3")
                .customer(customer);

        assertThrows(IllegalStateException.class, builder::build);
    }

    @Test
    void build_withoutCustomer_throwsException() {
        OrderBuilder builder = new OrderBuilder()
                .id("ORD-4")
                .product(product);

        assertThrows(IllegalStateException.class, builder::build);
    }
}
