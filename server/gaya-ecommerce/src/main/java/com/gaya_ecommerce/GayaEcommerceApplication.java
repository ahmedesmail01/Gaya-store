package com.gaya_ecommerce;

import com.gaya_ecommerce.designPatterns.Singleton;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GayaEcommerceApplication {

	public static void main(String[] args) {
		SpringApplication.run(GayaEcommerceApplication.class, args);

		Singleton consumer = Singleton.getInstance();
		Singleton anotherConsumer = Singleton.getInstance();

		System.out.println(consumer.getMessage("congratulations, you implemented the singleton pattern perfectly"));
		System.out.println(anotherConsumer.getMessage("i should not be printed"));
		System.out.println(consumer == anotherConsumer); // true
	}

}
