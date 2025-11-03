package com.yashdkadam.forms.service;

import java.util.List;

public interface IEmailService {
    List<String> fetchEmailsFromMicroservice(String formName);
}
