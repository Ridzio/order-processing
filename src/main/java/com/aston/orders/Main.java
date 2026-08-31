package com.aston.orders;

import com.aston.orders.adapter.ExternalBankApi;
import com.aston.orders.adapter.ExternalBankPaymentAdapter;
import com.aston.orders.builder.OrderBuilder;
import com.aston.orders.chain.FraudCheckHandler;
import com.aston.orders.chain.OrderValidationHandler;
import com.aston.orders.chain.PaymentCheckHandler;
import com.aston.orders.chain.StockCheckHandler;
import com.aston.orders.decorator.AddOnDecorator;
import com.aston.orders.decorator.BaseOrderPricing;
import com.aston.orders.decorator.OrderPricing;
import com.aston.orders.entity.AddOn;
import com.aston.orders.entity.Customer;
import com.aston.orders.entity.Order;
import com.aston.orders.entity.Product;
import com.aston.orders.proxy.ProductCatalog;
import com.aston.orders.proxy.ProductCatalogImpl;
import com.aston.orders.proxy.ProductCatalogProxy;
import com.aston.orders.strategy.CardPaymentStrategy;
import com.aston.orders.strategy.PayPalPaymentStrategy;
import com.aston.orders.strategy.PaymentStrategy;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String STORE_ACCOUNT_NUMBER = "40817810000000000001";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // PROXY — каталог товаров с кэшированием
        ProductCatalog catalog = new ProductCatalogProxy(new ProductCatalogImpl());

        System.out.println("=== Добро пожаловать в магазин ===");
        System.out.print("Введите ваше имя: ");
        String customerName = scanner.nextLine();
        Customer customer = new Customer("C1", customerName);

        Product product = chooseProduct(scanner, catalog);
        List<AddOn> chosenAddOns = chooseAddOns(scanner, product);

        // BUILDER — собираем заказ
        OrderBuilder orderBuilder = new OrderBuilder()
                .id("ORD-1001")
                .customer(customer)
                .product(product);
        chosenAddOns.forEach(orderBuilder::addAddOn);
        Order order = orderBuilder.build();

        PaymentStrategy paymentStrategy = choosePaymentStrategy(scanner);

        // CHAIN OF RESPONSIBILITY — цепочка проверок заказа
        OrderValidationHandler stockCheck = new StockCheckHandler(catalog);
        OrderValidationHandler fraudCheck = new FraudCheckHandler();
        OrderValidationHandler paymentCheck = new PaymentCheckHandler(paymentStrategy);
        stockCheck.setNext(fraudCheck).setNext(paymentCheck);

        String validationError = stockCheck.validate(order);
        if (validationError != null) {
            System.out.println("Заказ отклонён: " + validationError);
            return;
        }

        // DECORATOR — считаем итоговую цену, оборачивая базовую цену каждым выбранным доп.товаром
        OrderPricing pricing = new BaseOrderPricing(order);
        for (AddOn addOn : chosenAddOns) {
            pricing = new AddOnDecorator(pricing, addOn);
        }

        System.out.println();
        System.out.println("=== Итог заказа ===");
        System.out.printf("%s: %.2f руб.%n", pricing.describe(), pricing.getPrice());
        System.out.println("Способ оплаты: " + paymentStrategy.getName());

        boolean paid = paymentStrategy.pay(pricing.getPrice());
        System.out.println(paid ? "Заказ успешно оплачен" : "Ошибка оплаты");
    }

    private static Product chooseProduct(Scanner scanner, ProductCatalog catalog) {
        List<Product> products = catalog.findAll();
        System.out.println();
        System.out.println("Доступные товары:");
        for (int i = 0; i < products.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, products.get(i));
        }
        int choice = readIntInRange(scanner, "Выберите товар (номер): ", 1, products.size());
        return products.get(choice - 1);
    }

    private static List<AddOn> chooseAddOns(Scanner scanner, Product product) {
        List<AddOn> available = product.getAvailableAddOns();
        System.out.println();
        System.out.println("Доступные доп.товары для \"" + product.getName() + "\":");
        for (int i = 0; i < available.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, available.get(i));
        }
        System.out.print("Выберите доп.товары через запятую (например 1,3) или Enter, если не нужны: ");
        String line = scanner.nextLine().trim();
        if (line.isEmpty()) {
            return List.of();
        }
        return Arrays.stream(line.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .mapToInt(Integer::parseInt)
                .filter(i -> i >= 1 && i <= available.size())
                .distinct()
                .mapToObj(i -> available.get(i - 1))
                .toList();
    }

    private static PaymentStrategy choosePaymentStrategy(Scanner scanner) {
        System.out.println();
        System.out.println("Способ оплаты:");
        System.out.println("1. Оплата картой");
        System.out.println("2. Оплата через PayPal");
        System.out.println("3. Оплата через внешний банк (легаси-API, через Adapter)");
        int choice = readIntInRange(scanner, "Выберите способ оплаты (номер): ", 1, 3);

        return switch (choice) {
            case 1 -> {
                while (true) {
                    System.out.print("Введите номер карты (16 цифр): ");
                    try {
                        yield new CardPaymentStrategy(scanner.nextLine().trim());
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
            }
            case 2 -> {
                System.out.print("Введите email PayPal: ");
                yield new PayPalPaymentStrategy(scanner.nextLine().trim());
            }
            default -> {
                System.out.println("Перенаправляем вас на страницу оплаты...");
                yield new ExternalBankPaymentAdapter(new ExternalBankApi(), STORE_ACCOUNT_NUMBER);
            }

        };
    }

    private static int readIntInRange(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // fall through to error message below
            }
            System.out.printf("Введите число от %d до %d%n", min, max);
        }
    }
}
