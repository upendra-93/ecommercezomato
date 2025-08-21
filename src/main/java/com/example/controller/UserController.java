package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.example.service.EmailService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class UserController {

	
	
	@Autowired
	private EmailService emailService;
	
	@PostMapping("/send")
	public String sendEmail(@RequestParam String to,
							@RequestParam String subject,
							@RequestParam String body) {
		
		emailService.sendEmail(to,subject,body);
		return "Email Sent Successfully";
	}
	
	
}
