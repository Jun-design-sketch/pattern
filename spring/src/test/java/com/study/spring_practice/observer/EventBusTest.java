package com.study.spring_practice.observer;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import static org.junit.jupiter.api.Assertions.*;

class EventBusTest {

    @Test
    void consumer() {
        Consumer<String> printer = message -> {
            System.out.println(message);
        };

        printer.accept("Hello");
    }

    @Test
    void publishToAllListeners() {
        EventBus bus = new EventBus();
        List<String> received = new ArrayList<>();

        // Consumer<T>は関数型インタフェース(Single Abstract Method)なので
        // 即座に実装・代入できる
        bus.subscribe(event -> received.add("A:" + event));
        bus.subscribe(event -> received.add("B:" + event));

        bus.publish("START");
        bus.publish("STOP");

        assertEquals(
                List.of(
                        "A:START",
                        "B:START",
                        "A:STOP",
                        "B:STOP"
                ),
                received
        );
    }

    @Test
    void publishWithoutListeners() {
        EventBus bus = new EventBus();

        assertDoesNotThrow(() -> bus.publish("START"));
    }
}