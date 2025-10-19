package org.springframework.example.service;

import org.springframework.stereotype.Component;

@Component
public class UserService {
	public void print() {
		System.out.println("我是User服务");
	}
}
