package com.aston.orders.proxy;

import com.aston.orders.entity.Product;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Обоснование паттерна: в StockCheckHandler и в консольном меню мы дёргаем
 * каталог многократно, а реальный поход в БД/сервис — дорогой (см.
 * задержку в {@link ProductCatalogImpl}). Proxy добавляет кэширование
 * прозрачно для клиентского кода — оно работает всё с тем же интерфейсом
 * {@link ProductCatalog} и не знает про кэш.
 */
public class ProductCatalogProxy implements ProductCatalog {

    private final ProductCatalog realCatalog;
    private final Map<String, Product> cache = new HashMap<>();
    private List<Product> allProductsCache;

    public ProductCatalogProxy(ProductCatalog realCatalog) {
        this.realCatalog = realCatalog;
    }

    @Override
    public Product findById(String id) {
        if (cache.containsKey(id)) {
            return cache.get(id);
        }
        Product product = realCatalog.findById(id);
        cache.put(id, product);
        return product;
    }

    @Override
    public List<Product> findAll() {
        if (allProductsCache == null) {
            allProductsCache = realCatalog.findAll();
            allProductsCache.forEach(p -> cache.put(p.getId(), p));
        }
        return allProductsCache;
    }
}
