package org.springframework.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
	@Autowired
	private UserService userService;

	public void print() {
		System.out.println("我是Order服务");
		userService.print();
	}
}
