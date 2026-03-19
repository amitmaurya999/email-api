package com.email.controller;

import com.email.model.EmailRequest;
import com.email.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/email")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/send")
    public String sendEmail(@RequestBody EmailRequest request){

        boolean f = emailService.sendEmail(
                request.getSubject(),
                request.getMessage(),
                request.getTo()
        );

        return f ? "Email Sent Successfully" : "Email Failed";
    }
}