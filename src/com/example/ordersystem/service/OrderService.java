package com.example.ordersystem.service;

import com.example.ordersystem.strategy.PaymentStrategy;

public class OrderService {

    private PaymentStrategy paymentStrategy;

    public OrderService(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void processOrder(double amount) {
        paymentStrategy.pay(amount);
        System.out.println("Order processed successfully!");
    }
}