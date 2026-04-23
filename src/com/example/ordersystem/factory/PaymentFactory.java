package com.example.ordersystem.factory;

import com.example.ordersystem.strategy.*;

public class PaymentFactory {

    public static PaymentStrategy getPaymentMethod(String type) {
        switch (type.toLowerCase()) {
            case "card":
                return new CreditCardPayment();
            case "paypal":
                return new PayPalPayment();
            default:
                throw new IllegalArgumentException("Invalid payment type");
        }
    }
}