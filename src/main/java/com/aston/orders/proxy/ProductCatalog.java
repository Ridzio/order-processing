package com.aston.orders.proxy;

import com.aston.orders.entity.Product;

import java.util.List;

public interface ProductCatalog {

    Product findById(String id);

    List<Product> findAll();
}
