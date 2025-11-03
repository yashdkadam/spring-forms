package com.yashdkadam.forms.service.impl;

import com.yashdkadam.forms.service.IFormService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.stream.Collectors;

@Service
public class FormServiceImpl implements IFormService {

    @Override
    public void sendEmails(String formName) {

    }
}
