package com.aston.orders.chain;

import com.aston.orders.builder.OrderBuilder;
import com.aston.orders.entity.Customer;
import com.aston.orders.entity.Order;
import com.aston.orders.entity.Product;
import com.aston.orders.proxy.ProductCatalog;
import com.aston.orders.strategy.CardPaymentStrategy;
import com.aston.orders.strategy.PaymentStrategy;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class ChainTest {

    private final Customer customer = new Customer("C1", "Иван Иванов");
    private final Product knownProduct = new Product("P1", "Samsung", 19000, List.of());
    private final Product expensiveProduct = new Product("P2", "Дорогой товар", 2_000_000, List.of());


    private final ProductCatalog fakeCatalog = new ProductCatalog() {
        private final Map<String, Product> data = Map.of("P1", knownProduct, "P2", expensiveProduct);

        @Override
        public Product findById(String id) {
            return data.get(id);
        }

        @Override
        public List<Product> findAll() {
            return List.copyOf(data.values());
        }
    };

    @Test
    void stockCheck_rejectsUnknownProduct() {
        Product unknownProduct = new Product("P999", "Несуществующий", 100, List.of());
        Order order = new OrderBuilder().id("O1").customer(customer).product(unknownProduct).build();

        OrderValidationHandler stockCheck = new StockCheckHandler(fakeCatalog);

        assertNotNull(stockCheck.validate(order));
    }

    @Test
    void fraudCheck_rejectsTooLargeAmount() {
        Order order = new OrderBuilder().id("O2").customer(customer).product(expensiveProduct).build();

        OrderValidationHandler fraudCheck = new FraudCheckHandler();

        assertNotNull(fraudCheck.validate(order));
    }

    @Test
    void paymentCheck_rejectsNullStrategy() {
        Order order = new OrderBuilder().id("O3").customer(customer).product(knownProduct).build();

        OrderValidationHandler paymentCheck = new PaymentCheckHandler(null);

        assertNotNull(paymentCheck.validate(order));
    }

    @Test
    void fullChain_passesValidOrder() {
        Order order = new OrderBuilder().id("O4").customer(customer).product(knownProduct).build();
        PaymentStrategy payment = new CardPaymentStrategy("1234567812345678");

        OrderValidationHandler stockCheck = new StockCheckHandler(fakeCatalog);
        OrderValidationHandler fraudCheck = new FraudCheckHandler();
        OrderValidationHandler paymentCheck = new PaymentCheckHandler(payment);
        stockCheck.setNext(fraudCheck).setNext(paymentCheck);

        assertNull(stockCheck.validate(order));
    }
}
