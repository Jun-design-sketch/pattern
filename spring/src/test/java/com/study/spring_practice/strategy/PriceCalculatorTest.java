package com.study.spring_practice.strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PriceCalculatorTest {

    @Test
    void calculatesWithoutDiscount() {
        PriceCalculator calculator =
                new PriceCalculator(price -> price);

        assertEquals(1000, calculator.calculate(1000));
    }

    @Test
    void calculatesPercentageDiscount() {
        PriceCalculator calculator =
                new PriceCalculator(price -> price * 90 / 100);

        assertEquals(900, calculator.calculate(1000));
    }

    @Test
    void calculatesFixedDiscount() {
        PriceCalculator calculator =
                new PriceCalculator(price -> price - 200);

        assertEquals(800, calculator.calculate(1000));
    }
}
