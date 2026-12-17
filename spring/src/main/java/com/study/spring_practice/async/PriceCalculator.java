package com.study.spring_practice.async;

import java.util.concurrent.CompletableFuture;

public class PriceCalculator {

    // 非同期処理における責務の分離
    // ・処理の実行
    // ・処理結果の合成
    // ・処理結果の待機と取得
    //
    // CompletableFutureを返すことで、
    // 結果を待機するタイミングの決定を呼び出し側に委ねる。
    public CompletableFuture<Integer> calculate(
            CompletableFuture<Integer> price,
            CompletableFuture<Integer> shippingFee
    )  {
        return price.thenCombine(shippingFee, (a, b) -> a + b);
    }
}
