package com.aston.orders.proxy;

import com.aston.orders.entity.Product;

import java.util.HashMap;
import java.util.Map;

/**
 * Обоснование паттерна: в StockCheckHandler мы дёргаем каталог на каждый
 * товар в заказе, а реальный поход в БД/сервис — дорогой (см. задержку
 * в {@link ProductCatalogImpl}). Proxy добавляет кэширование прозрачно
 * для клиентского кода — StockCheckHandler работает всё с тем же
 * интерфейсом {@link ProductCatalog} и не знает про кэш.
 */
public class ProductCatalogProxy implements ProductCatalog {

    private final ProductCatalog realCatalog;
    private final Map<String, Product> cache = new HashMap<>();

    public ProductCatalogProxy(ProductCatalog realCatalog) {
        this.realCatalog = realCatalog;
    }

    @Override
    public Product findById(String id) {
        if (cache.containsKey(id)) {
            System.out.println("[Proxy] Товар " + id + " взят из кэша");
            return cache.get(id);
        }
        Product product = realCatalog.findById(id);
        cache.put(id, product);
        return product;
    }
}
