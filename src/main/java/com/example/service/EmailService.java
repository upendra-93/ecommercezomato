package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
	
	@Autowired
	JavaMailSender javaMailSender;
	
	public void sendEmail(String to,String subject,String body)
	{
		SimpleMailMessage msg =new SimpleMailMessage();
		msg.setTo(to);
		msg.setFrom("upendranalamala143@gmail.com");
		msg.setText(body);
		msg.setSubject(subject);
		
		javaMailSender.send(msg);
	}

}
