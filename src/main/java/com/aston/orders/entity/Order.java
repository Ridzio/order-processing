package com.aston.orders.entity;

import java.util.Collections;
import java.util.List;


public class Order {

    private final String id;
    private final Customer customer;
    private final Product product;
    private final List<AddOn> selectedAddOns;

    public Order(String id, Customer customer, Product product, List<AddOn> selectedAddOns) {
        this.id = id;
        this.customer = customer;
        this.product = product;
        this.selectedAddOns = selectedAddOns;
    }

    public String getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Product getProduct() {
        return product;
    }

    public List<AddOn> getSelectedAddOns() {
        return Collections.unmodifiableList(selectedAddOns);
    }
}
