package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

// @Service
public class OrderService {
    private PaymentService paymentService;

    public OrderService(PaymentService paymentService, int x) {}
    
    // Needed autowired if there are multiple constructors
    @Autowired
    // If there is no qualifier @primary will be used among multiple beans
    // public OrderService(@Qualifier("stripe") PaymentService paymentService) {
    public OrderService(PaymentService paymentService) {    
        this.paymentService = paymentService;
        System.out.println("OrderService Created");
    }

    // Will be called after initialization
    @PostConstruct
    public void init() {
        System.out.println("OrderService PostConstruct");
    }

    // Will be called before destroying beans
    @PreDestroy
    public void cleanup() {
        System.out.println("OrderService PreDestroy");
    }

    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void placeOrder() {
        // Tightly coupled / Without Dependency Injection
        paymentService.processPayment(10);
    }
}
