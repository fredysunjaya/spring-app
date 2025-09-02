package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		// Spring is a container, and beans are managed objects
		// With beans (Springs Container => manage object automatically)
		// ApplicationContext context = SpringApplication.run(DemoApplication.class, args);
		
		// To Close the application manually
		// ConfigurableApplicationContext context = SpringApplication.run(DemoApplication.class, args);
		
		// Bean Scope singleton only created once and reuse on orderService2
		// var orderService = context.getBean(OrderService.class);
		// var orderService2 = context.getBean(OrderService.class);
		// context.getBean(HeavyResource.class);
		// orderService.placeOrder();
		// context.close();

		// Without beans => Manage object manually
		// var orderService = new OrderService(new StripePaymentService());
		// var orderService2 = new OrderService(new PaypalPaymentService());
		// orderService.placeOrder();
		// orderService2.placeOrder();

		// OrderService orderService = new OrderService(new PaypalPaymentService());
		// orderService.setPaymentService(new PaypalPaymentService());

		// orderService.placeOrder();

		// Exercise 1
		// ApplicationContext context = SpringApplication.run(DemoApplication.class, args);
		// var notificationManager = context.getBean(NotificationManager.class);
		// notificationManager.sendNotification("Hello World");

		// Exercise 2
		ApplicationContext context = SpringApplication.run(DemoApplication.class, args);
		var userService = context.getBean(UserService.class);
		User user = new User(0, "user@gmail.com", "user123", "user");
		userService.registerUser(user);
		userService.registerUser(user);
	}

}
