package com.yashdkadam.forms.controller;

import com.yashdkadam.forms.constants.FormConstants;
import com.yashdkadam.forms.dto.EmailResponseDto;
import com.yashdkadam.forms.dto.ResponseDto;
import com.yashdkadam.forms.dto.ResponseTableBodyDto;
import com.yashdkadam.forms.service.IEmailService;
import com.yashdkadam.forms.service.IFormService;
import com.yashdkadam.forms.util.EmailSender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
@RequestMapping("/api/form")
public class FormController {

    @Autowired
    private IEmailService iEmailService;
    private EmailSender emailSender;

    public FormController(IEmailService iEmailService, EmailSender emailSender) {
        this.iEmailService = iEmailService;
        this.emailSender = emailSender;
    }

    @PostMapping("/send-emails/")
    public ResponseEntity<Map<String, Object>> sendEmailsToFormUsers(@RequestBody EmailResponseDto emailResponseDto) {
        List<String> emails = iEmailService.fetchEmailsFromMicroservice(emailResponseDto.getFormName());

        String subject = emailResponseDto.getSubject();
        String body = emailResponseDto.getBody();

        emailSender.sendEmailsToRecipients(emails, subject, body);

        Map<String, Object> response = new HashMap<>();
        response.put("statusCode", "Emails sent successfully");
        response.put("statusMsg", emails);

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }
}
