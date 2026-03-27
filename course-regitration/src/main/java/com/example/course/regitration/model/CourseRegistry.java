package com.example.course.regitration.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Generated;

@Data
@Entity
public class CourseRegistry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private  String emailId;
    private String coursename;
    private String phoneno;

    public CourseRegistry(String name, String emailId, String coursename, String phoneno) {
        this.name = name;
        this.emailId =  emailId;
        this.coursename = coursename;
        this.phoneno = phoneno;
    }

    public CourseRegistry() {

    }
}
