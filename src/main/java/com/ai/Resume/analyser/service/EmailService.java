package com.ai.Resume.analyser.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String senderEmail;

    public void sendOtp(String receiverEmail, String otp) {

        try {

            SimpleMailMessage message = new SimpleMailMessage();

            message.setFrom(senderEmail);

            message.setTo(receiverEmail);

            message.setSubject("Resume Analyser OTP Verification");

            message.setText("Your OTP is: " + otp);

            mailSender.send(message);

            System.out.println("OTP Email Sent Successfully");

        }
        catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }
}