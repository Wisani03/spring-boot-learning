package com.wimab.firstspringbootapp.service;

import org.springframework.stereotype.Service;

@Service
public class ApplicationService {

    public String processApplication() {
        return "Application processed successfully!";
    }

}