package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {
    @Value("${payment-gateway}")
    private String paymentService;

    @Bean
    public PaymentService stripe() {
        return new StripePaymentService();
    }

    @Bean
    public PaymentService paypal() {
        return new PaypalPaymentService();
    }

    @Bean
    // This scope make every time initialized, it will create new beans
    // @Scope("prototype")
    public OrderService orderService() {
        if(this.paymentService.equals("stripe"))
            return new OrderService(stripe());
        else if(this.paymentService.equals("paypal"))
            return new OrderService(paypal());
        
        return null;
    }
}
