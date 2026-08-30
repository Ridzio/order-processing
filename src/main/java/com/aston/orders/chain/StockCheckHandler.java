package com.aston.orders.chain;

import com.aston.orders.entity.Order;
import com.aston.orders.entity.Product;
import com.aston.orders.proxy.ProductCatalog;

public class StockCheckHandler extends OrderValidationHandler {

    private final ProductCatalog catalog;

    public StockCheckHandler(ProductCatalog catalog) {
        this.catalog = catalog;
    }

    @Override
    protected String check(Order order) {
        for (Product product : order.getProducts()) {
            if (catalog.findById(product.getId()) == null) {
                return "Товар не найден в каталоге: " + product.getId();
            }
        }
        return null;
    }
}
