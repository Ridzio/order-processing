package com.aston.orders.strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StrategyTest {

    @Test
    void cardPayment_acceptsValid16DigitNumber() {
        CardPaymentStrategy strategy = new CardPaymentStrategy("1234567812345678");

        assertTrue(strategy.pay(1000));
        assertEquals("Оплата картой", strategy.getName());
    }

    @Test
    void cardPayment_rejectsTooShortNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> new CardPaymentStrategy("12345"));
    }

    @Test
    void cardPayment_rejectsNonDigitCharacters() {
        assertThrows(IllegalArgumentException.class,
                () -> new CardPaymentStrategy("abcd567812345678"));
    }

    @Test
    void cardPayment_rejectsNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new CardPaymentStrategy(null));
    }

    @Test
    void payPalPayment_returnsSuccessAndCorrectName() {
        PayPalPaymentStrategy strategy = new PayPalPaymentStrategy("user@example.com");

        assertTrue(strategy.pay(500));
        assertEquals("Оплата через PayPal", strategy.getName());
    }
}
