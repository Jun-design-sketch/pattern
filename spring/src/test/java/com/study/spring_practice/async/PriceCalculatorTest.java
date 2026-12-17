package com.study.spring_practice.async;

import org.junit.jupiter.api.Test;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

import static org.junit.jupiter.api.Assertions.*;

class PriceCalculatorTest {

    private final PriceCalculator calculator =
            new PriceCalculator();

    @Test
    void combinesResults() {
        var price = CompletableFuture.completedFuture(3000);
        var fee = CompletableFuture.completedFuture(500);

        var result = calculator.calculate(price, fee);

        assertEquals(3500, result.join());
    }

    @Test
    void waitsForBothResults() {
        var price = new CompletableFuture<Integer>();
        var fee = new CompletableFuture<Integer>();

        var result = calculator.calculate(price, fee);

        assertFalse(result.isDone());

        price.complete(3000);
        assertFalse(result.isDone());

        fee.complete(500);
        assertEquals(3500, result.join());
    }

    @Test
    void propagatesFailure() {
        var price = CompletableFuture.<Integer>failedFuture(
                new IllegalStateException("API Error")
        );
        var fee = CompletableFuture.completedFuture(500);

        var result = calculator.calculate(price, fee);

        assertThrows(
                CompletionException.class,
                result::join
        );
    }
}
