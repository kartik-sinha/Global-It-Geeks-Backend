package com.example.Global_ITGeeks.Contact.service;

import com.example.Global_ITGeeks.Contact.dto.ContactRequest;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendContactMail(ContactRequest request) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo("kartiksinha520@gmail.com");
        message.setSubject("[Contact] " + request.getSubject());

        message.setText(
                "Name: " + request.getName() + "\n" +
                        "Email: " + request.getEmail() + "\n\n" +
                        "Message:\n" + request.getMessage()
        );

        // THIS IS THE KEY LINE
        message.setReplyTo(request.getEmail());

        mailSender.send(message);
    }
}
