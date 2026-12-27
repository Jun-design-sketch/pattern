package com.study.spring_practice.adapter;

public class PaymentAdapter implements PaymentProcessor {
    private final ExternalPaymentClient epc;

    public PaymentAdapter(ExternalPaymentClient epc) {
        this.epc = epc;
    }

    // Adapterパターン：インターフェース間の互換性を確保する
    // 内部と外部のインターフェースの差異を吸収する
    // 入力値・戻り値の変換責務をAdapterに集約する
    // 実際の決済処理は外部ライブラリに委譲する
    @Override
    public boolean pay(int amount) {
        String converted = String.valueOf(amount);
        String externalCalculate = epc.charge(converted);
        // Boolean payable = externalCalculate.equals("SUCCESS") ? true : false;
        // return payable;
        return "SUCCESS".equals(externalCalculate);
    }
}
