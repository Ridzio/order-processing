package com.aston.orders.chain;

import com.aston.orders.entity.Order;
import com.aston.orders.proxy.ProductCatalog;

public class StockCheckHandler extends OrderValidationHandler {

    private final ProductCatalog catalog;

    public StockCheckHandler(ProductCatalog catalog) {
        this.catalog = catalog;
    }

    @Override
    protected String check(Order order) {
        String productId = order.getProduct().getId();
        if (catalog.findById(productId) == null) {
            return "Товар не найден в каталоге: " + productId;
        }
        return null;
    }
}
