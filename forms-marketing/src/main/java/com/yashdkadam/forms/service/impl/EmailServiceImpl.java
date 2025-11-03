package com.yashdkadam.forms.service.impl;

import com.yashdkadam.forms.service.IEmailService;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class EmailServiceImpl implements IEmailService {

    private final RestTemplate restTemplate;

    public EmailServiceImpl(RestTemplateBuilder restTemplateBuilder) {
        this.restTemplate = restTemplateBuilder.build();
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
                }
            }
        } catch (Exception e) {
            System.out.println("Error fetching emails: " + e.getMessage());
        }

        return List.of(); // Return empty list if something goes wrong
    }
}