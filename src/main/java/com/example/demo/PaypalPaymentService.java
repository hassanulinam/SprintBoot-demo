package com.example.demo;

import org.springframework.stereotype.Service;

@Service("paypal")
public class PaypalPaymentService implements PaymentService {

    @Override
    public void processPayment(int amount) {
        System.out.println("PAYPAL");
        System.out.println("Amount: $" + amount);
    }
}
