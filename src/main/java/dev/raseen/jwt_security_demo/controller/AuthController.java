package dev.raseen.jwt_security_demo.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.raseen.jwt_security_demo.util.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired
	private JwtUtil jwtUtil;
	
	
	@PostMapping("/login")
	public Map<String, String> login(@RequestBody Map<String, String> request) {
		String username = request.get("username");
		String password = request.get("password");
		
		 if ("user".equals(username) && "password".equals(password)) {
			 String token = jwtUtil.generateToken(username);
		        return Map.of("token", token);
		 } else {
			 throw new RuntimeException("Invalid credentials");
		 }
	}
}
