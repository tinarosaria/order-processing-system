package com.example.ordersystem.main;

import com.example.ordersystem.factory.PaymentFactory;
import com.example.ordersystem.service.OrderService;
import com.example.ordersystem.strategy.PaymentStrategy;

public class Main {

    public static void main(String[] args) {

        PaymentStrategy payment = PaymentFactory.getPaymentMethod("PayPAL");

        OrderService orderService = new OrderService(payment);
        orderService.processOrder(100.0);
    }
}