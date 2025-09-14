package com.example.demo;

import java.lang.module.ModuleDescriptor.Builder;
import java.math.BigDecimal;

import org.springframework.boot.SpringApplication;

import com.example.demo.entities.Address;
import com.example.demo.entities.Category;
import com.example.demo.entities.Product;
import com.example.demo.entities.Profile;
import com.example.demo.entities.Tag;
import com.example.demo.entities.User;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		// var user = new User(1L, "name", "email", "password");
		// // user.setName("John");
		// // user.setEmail("john@gmail.com");
		// // user.setPassword("asd");

		// Using builder to make Instance
		// var user = User.builder()
		// 	.name("John")
		// 	.password("asd")
		// 	.build();

		// var address = Address.builder()
		// 	.street("street")
		// 	.city("city")
		// 	.state("state")
		// 	.zip("zip")
		// 	.build();

		// user.addAddress(address);
		// user.removeAddress(address);

		// user.addTag("tags 1");

		// var profile = Profile.builder()
		// 	.bio("bio")
		// 	.build();
		
		// user.setProfile(profile);

		// System.out.println(user.toString());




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
		// ApplicationContext context = SpringApplication.run(DemoApplication.class, args);
		// var userService = context.getBean(UserService.class);
		// User user = new User(0, "user@gmail.com", "user123", "user");
		// userService.registerUser(user);
		// userService.registerUser(user);

		// Exercise 3
		var category = new Category("category 1");
		var product = Product.builder()
			.name("asd")
			.price(BigDecimal.valueOf(3.21))	
			.build();

		product.addCategory(category);
		System.out.println(product.toString());
	}

}
