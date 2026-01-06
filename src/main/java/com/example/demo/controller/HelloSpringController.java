package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloSpringController {

	@GetMapping("/helloSpring")
	public String hello() {
		// HTMLテンプレートにhelloSpring.htmlを返す。
		return "hello-spring";
	}
}
