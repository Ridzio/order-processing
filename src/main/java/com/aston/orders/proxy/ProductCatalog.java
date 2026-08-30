package com.aston.orders.proxy;

import com.aston.orders.entity.Product;

public interface ProductCatalog {

    Product findById(String id);
}
