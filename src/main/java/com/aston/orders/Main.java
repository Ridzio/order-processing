package com.aston.orders;

import com.aston.orders.adapter.ExternalBankApi;
import com.aston.orders.adapter.ExternalBankPaymentAdapter;
import com.aston.orders.builder.OrderBuilder;
import com.aston.orders.chain.FraudCheckHandler;
import com.aston.orders.chain.OrderValidationHandler;
import com.aston.orders.chain.PaymentCheckHandler;
import com.aston.orders.chain.StockCheckHandler;
import com.aston.orders.decorator.BaseOrderPricing;
import com.aston.orders.decorator.GiftWrapDecorator;
import com.aston.orders.decorator.InsuranceDecorator;
import com.aston.orders.decorator.OrderPricing;
import com.aston.orders.entity.Customer;
import com.aston.orders.entity.Order;
import com.aston.orders.entity.Product;
import com.aston.orders.proxy.ProductCatalog;
import com.aston.orders.proxy.ProductCatalogImpl;
import com.aston.orders.proxy.ProductCatalogProxy;
import com.aston.orders.strategy.CardPaymentStrategy;
import com.aston.orders.strategy.PaymentStrategy;

public class Main {

    public static void main(String[] args) {

        // 1. BUILDER — собираем заказ
        Customer customer = new Customer("C1", "Иван Иванов");
        Order order = new OrderBuilder()
                .id("ORD-1001")
                .customer(customer)
                .addProduct(new Product("P1", "Клавиатура", 2500))
                .addProduct(new Product("P2", "Мышь", 800))
                .withGiftWrap()
                .withInsurance()
                .build();

        System.out.println("Заказ собран: " + order.getId() + " для " + customer.getName());

        // 2. PROXY — доступ к каталогу товаров с кэшированием
        ProductCatalog catalog = new ProductCatalogProxy(new ProductCatalogImpl());

        // 3. STRATEGY (+ ADAPTER для одного из способов оплаты)
        PaymentStrategy cardPayment = new CardPaymentStrategy("1234567812345678");
        PaymentStrategy bankAdapterPayment =
                new ExternalBankPaymentAdapter(new ExternalBankApi(), "40817810000000000001");

        PaymentStrategy chosenPayment = cardPayment; // можно заменить на bankAdapterPayment

        // 4. CHAIN OF RESPONSIBILITY — цепочка проверок заказа
        OrderValidationHandler stockCheck = new StockCheckHandler(catalog);
        OrderValidationHandler fraudCheck = new FraudCheckHandler();
        OrderValidationHandler paymentCheck = new PaymentCheckHandler(chosenPayment);
        stockCheck.setNext(fraudCheck).setNext(paymentCheck);

        String validationError = stockCheck.validate(order);
        if (validationError != null) {
            System.out.println("Заказ отклонён: " + validationError);
            return;
        }
        System.out.println("Заказ прошёл все проверки");

        // 5. DECORATOR — считаем итоговую цену с надбавками
        OrderPricing pricing = new BaseOrderPricing(order);
        if (order.isGiftWrap()) {
            pricing = new GiftWrapDecorator(pricing);
        }
        if (order.isInsured()) {
            pricing = new InsuranceDecorator(pricing);
        }
        System.out.printf("%s: %.2f руб.%n", pricing.describe(), pricing.getPrice());

        // Оплата
        System.out.println("Способ оплаты: " + chosenPayment.getName());
        boolean paid = chosenPayment.pay(pricing.getPrice());
        System.out.println(paid ? "Заказ успешно оплачен" : "Ошибка оплаты");
    }
}
