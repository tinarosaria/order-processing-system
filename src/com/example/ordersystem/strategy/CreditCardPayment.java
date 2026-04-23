package com.example.ordersystem.strategy;

public class CreditCardPayment implements PaymentStrategy {

	@Override
	public void pay(double amount) {
		System.out.println("Paid " + amount + " using Credit Card");	
	}
}
