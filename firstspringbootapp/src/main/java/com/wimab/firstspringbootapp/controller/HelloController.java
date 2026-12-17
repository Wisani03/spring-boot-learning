package com.wimab.firstspringbootapp.controller;

import com.wimab.firstspringbootapp.service.ApplicationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.wimab.firstspringbootapp.model.Application;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.validation.Valid;
import org.springframework.jdbc.core.JdbcTemplate;

@RestController
public class HelloController {

    private final JdbcTemplate jdbcTemplate;

    @GetMapping("/hello")
    public String sayHello(){
        return "Hello Spring boot!";
    }

    @GetMapping("/application")
    public Application getApplication(){

        Application application = new Application();

        application.setApplicationNumber("ST-2026-00001");
        application.setStatus("Under review");
        application.setProvince("Gauteng");

        return application;
    }

    @PostMapping("/application")
    public Application createApplication(@Valid @RequestBody Application application){
        return application;
    }

    @PutMapping("/application")
    public Application updateApplication(@RequestBody Application application){
        return application;
    }

    @DeleteMapping("/application")
    public String deleteApplication(){
        return "Application Successfully deleted!";
    }

    @GetMapping("/application/{applicationNumber}")
    public String getApplicationByNumber(@PathVariable String applicationNumber){
        return "Application Number: " + applicationNumber;
    }

    @GetMapping("/applications")
    public String getApplicationByProvince(@RequestParam String province){
        return "Application from: " + province;
    }

    private final ApplicationService applicationService;

    public HelloController(ApplicationService applicationService, JdbcTemplate jdbcTemplate) {
        this.applicationService = applicationService;
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/process-application")
    public String processApplication(){
        return applicationService.processApplication();
    }

    @GetMapping("/database-test")
    public String testDatabaseConnection() {
        jdbcTemplate.execute("SELECT 1");
        return "Database connection successful!";
    }
}
