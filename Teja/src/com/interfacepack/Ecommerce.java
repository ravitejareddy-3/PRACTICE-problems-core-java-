package com.interfacepack;
//You are designing an online payment processing system for an e-commerce

//application. Customers can pay through various modes like Credit Card, UPI, and
//PayPal. Each payment type has its own way of validation and payment
//processing.
//Design a Java program using abstraction that:
//● Defines a common interface for all payment types.
//● Implements specific payment logic for Credit Card, UPI, and PayPal.
//● Demonstrates usage in a main method.
//Use interface-based abstraction in your solution.
//

public interface Ecommerce {
	//void PayMent(double amount);

	boolean validate(long a, int b);

	void PayMent(double amount,long a, int b) ;

}
