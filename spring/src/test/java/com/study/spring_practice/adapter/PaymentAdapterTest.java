package com.study.spring_practice.adapter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PaymentAdapterTest {

    private final PaymentProcessor processor =
            new PaymentAdapter(new ExternalPaymentClient());

    @Test
    void successfulPayment() {
        assertTrue(processor.pay(1000));
    }

    @Test
    void zeroAmountPayment() {
        assertFalse(processor.pay(0));
    }

    @Test
    void negativeAmountPayment() {
        assertFalse(processor.pay(-100));
    }
}