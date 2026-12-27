package com.study.spring_practice.adapter;

public class ExternalPaymentClient {

    public String charge(String amount) {
        if (Integer.parseInt(amount) > 0) {
            return "SUCCESS";
        }
        return "FAILED";
    }
}