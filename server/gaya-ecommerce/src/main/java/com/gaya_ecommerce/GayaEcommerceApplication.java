package com.gaya_ecommerce;

import com.gaya_ecommerce.designPatterns.Singleton;
import com.gaya_ecommerce.designPatterns.builder.Pizza;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GayaEcommerceApplication {

	public static void main(String[] args) {
		SpringApplication.run(GayaEcommerceApplication.class, args);

//		Singleton consumer = Singleton.getInstance();
//		Singleton anotherConsumer = Singleton.getInstance();
//
//		System.out.println(consumer.getMessage("congratulations, you implemented the singleton pattern perfectly"));
//		System.out.println(anotherConsumer.getMessage("i should not be printed"));
//		System.out.println(consumer == anotherConsumer); // true

//		builder pattern
		Pizza margretta = new Pizza.Builder(1, "thin").build();

		Pizza seaFood = new Pizza.Builder(2, "crunchy").sauce(true).spicy(2).mashroom(false).build();

		System.out.println(margretta);
		System.out.println(seaFood);
	}

}
