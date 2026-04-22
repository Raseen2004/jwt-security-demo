package dev.raseen.jwt_security_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping
public class HelloController {

	
	@GetMapping("/public")
	public String publicApi() {
		return "This is public";
	}
	
	@GetMapping("/private")
	public String privateApi() {
		return "This is private";
	}
}
