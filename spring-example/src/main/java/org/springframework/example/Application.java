package org.springframework.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.example.config.AppConfig;
import org.springframework.example.service.OrderService;

public class Application {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		OrderService orderService = (OrderService) context.getBean("orderService");
		orderService.print();
	}
}
