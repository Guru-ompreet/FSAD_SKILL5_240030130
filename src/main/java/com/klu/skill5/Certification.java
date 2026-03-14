package com.klu.skill5;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 101;
    private String name = "Spring Certification";
    private String dateOfCompletion = "10-03-2026";

    public String toString() {
        return "Certification ID: " + id +
               "\nCertification Name: " + name +
               "\nCompletion Date: " + dateOfCompletion;
    }
}