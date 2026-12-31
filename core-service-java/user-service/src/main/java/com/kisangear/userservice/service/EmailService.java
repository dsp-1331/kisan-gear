package com.kisangear.userservice.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmailService {
	private final JavaMailSender mailSender;

    public void sendOtpEmail(String toEmail, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("KisanGear - Account Verification OTP");
        message.setText("Your OTP for KisanGear registration is: " + otp + "\nThis OTP expires in 10 minutes.");
        mailSender.send(message);
	
    }
}
