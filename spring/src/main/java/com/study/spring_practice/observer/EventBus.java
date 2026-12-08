package com.study.spring_practice.observer;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

// Consumer<T> : 何を実行するか
// subscribe() : どの動作を実行対象に登録するか
// publish() : いつ、どのイベントをConsumer<T>に伝えるか

// EventBusは、実行する処理の具体的な内容を知らない
// Observer: 変化が発生したとき、登録済みの観察者に通知する
// 通知する側と、通知を受けて処理する側の責務を分離する。

// 責任の分離 > Separation of Concerns, SoC
// 緩い結合 > Loose Coupling
public class EventBus {
    private final List<Consumer<String>> keepListener;

    public EventBus() {
        this.keepListener = new ArrayList<>();
    }

    public void subscribe(Consumer<String> listener) {
        keepListener.add(listener);
    }

    public void publish(String event) {
        for(Consumer<String> eachListener : keepListener) {
            eachListener.accept(event);
        }
    }
}
