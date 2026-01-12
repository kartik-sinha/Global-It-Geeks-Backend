package com.example.Global_ITGeeks.Contact.controller;



import com.example.Global_ITGeeks.Contact.dto.ContactRequest;
import com.example.Global_ITGeeks.Contact.service.EmailService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "http://localhost:5173") // frontend URL
public class ContactController {

    private final EmailService emailService;

    public ContactController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping
    public ResponseEntity<String> sendMessage(
            @Valid @RequestBody ContactRequest request
    ) {
        emailService.sendContactMail(request);
        return ResponseEntity.ok("Message sent successfully");
    }
}
