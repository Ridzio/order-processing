package com.aston.orders.proxy;

import com.aston.orders.entity.Product;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class ProxyTest {

    @Test
    void findById_callsRealCatalogOnlyOnceForSameId() {
        CountingCatalog realCatalog = new CountingCatalog();
        ProductCatalog proxy = new ProductCatalogProxy(realCatalog);

        Product first = proxy.findById("P1");
        Product second = proxy.findById("P1");

        assertSame(first, second, "Оба вызова должны вернуть один и тот же объект из кэша");
        assertEquals(1, realCatalog.callCount, "Реальный каталог должен быть вызван только один раз");
    }

    @Test
    void findById_callsRealCatalogSeparatelyForDifferentIds() {
        CountingCatalog realCatalog = new CountingCatalog();
        ProductCatalog proxy = new ProductCatalogProxy(realCatalog);

        proxy.findById("P1");
        proxy.findById("P2");

        assertEquals(2, realCatalog.callCount);
    }


    private static class CountingCatalog implements ProductCatalog {
        int callCount = 0;

        @Override
        public Product findById(String id) {
            callCount++;
            return new Product(id, "Товар " + id, 1000, List.of());
        }

        @Override
        public List<Product> findAll() {
            callCount++;
            return List.of();
        }
    }
}
