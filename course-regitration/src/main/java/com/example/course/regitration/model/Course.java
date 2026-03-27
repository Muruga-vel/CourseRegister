package com.example.course.regitration.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Course {
    @Id
    private int course_id;
    private String name;
    private String course_Duration;
    private String trainer_name;
}
