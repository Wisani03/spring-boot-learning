package com.wimab.firstspringbootapp.model;

import jakarta.validation.constraints.NotBlank;

public class Application {

    @NotBlank
    private String applicationNumber;
    @NotBlank
    private String status;
    @NotBlank
    private String province;


    public String getApplicationNumber() {
        return applicationNumber;
    }

    public void setApplicationNumber(String applicationNumber) {
        this.applicationNumber = applicationNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }
}
