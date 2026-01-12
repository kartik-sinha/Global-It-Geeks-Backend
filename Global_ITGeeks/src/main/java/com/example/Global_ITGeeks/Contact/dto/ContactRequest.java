package com.example.Global_ITGeeks.Contact.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.Email;


public class ContactRequest {

    @NotBlank
    @Size(max = 100)
    private String name;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    @Size(max = 150)
    private String subject;

    @NotBlank
    @Size(max = 2000)
    private String message;

    public @NotBlank @Size(max = 100) String getName() {
        return name;
    }

    public void setName(@NotBlank @Size(max = 100) String name) {
        this.name = name;
    }

    public @Email @NotBlank String getEmail() {
        return email;
    }

    public void setEmail(@Email @NotBlank String email) {
        this.email = email;
    }

    public @NotBlank @Size(max = 150) String getSubject() {
        return subject;
    }

    public void setSubject(@NotBlank @Size(max = 150) String subject) {
        this.subject = subject;
    }

    public @NotBlank @Size(max = 2000) String getMessage() {
        return message;
    }

    public void setMessage(@NotBlank @Size(max = 2000) String message) {
        this.message = message;
    }
}
