package com.yashdkadam.forms.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.mail.*;
import javax.mail.internet.*;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class EmailSender {

    @Value("${email.sender}")
    private String fromEmail;

    @Value("${email.password}")
    private String password;

    private final RestTemplate restTemplate;

    public EmailSender(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<String> fetchEmailsFromMicroservice(String formName) {
        String url = "http://localhost:8080/api/form/emails/" + formName + "?formName=" + formName;

        try {
            ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                Object emailsObj = response.getBody().get("statusMsg");
                if (emailsObj instanceof List<?>) {
                    return ((List<?>) emailsObj).stream()
                            .map(Object::toString)
                            .collect(Collectors.toList());
                } else {
                    System.out.println("Unexpected format for statusMsg: " + emailsObj);
                }
            } else {
                System.out.println("Failed to fetch emails. Status: " + response.getStatusCode());
            }
        } catch (Exception e) {
            System.out.println("Error fetching emails: " + e.getMessage());
        }

        return List.of(); // Return empty list if something goes wrong
    }

    public void sendEmailsToRecipients(List<String> recipients, String subject, String body) {
        if (recipients == null || recipients.isEmpty()) {
            System.out.println("No recipients found.");
            return;
        }

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587"); // Correct port for TLS
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true"); // Enable STARTTLS
        props.put("mail.smtp.ssl.trust", "smtp.gmail.com");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, password);
            }
        });

        for (String recipient : recipients) {
            try {
                Message message = new MimeMessage(session);
                message.setRecipient(Message.RecipientType.TO, new InternetAddress(recipient));
                message.setSubject(subject);
                message.setText(body);

                Transport.send(message);
                System.out.println("Email sent successfully to: " + recipient);

            } catch (MessagingException e) {
                System.err.println("Failed to send email to: " + recipient);
                e.printStackTrace();
            }
        }
    }
}