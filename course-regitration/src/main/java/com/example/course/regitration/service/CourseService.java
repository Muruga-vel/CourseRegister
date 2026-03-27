package com.example.course.regitration.service;

import com.example.course.regitration.model.Course;
import com.example.course.regitration.model.CourseRegistry;
import com.example.course.regitration.repository.CourseRepo;
import com.example.course.regitration.repository.courseRegistryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    CourseRepo courserepo;

    @Autowired
    courseRegistryRepo courseRegistryRepo;

    public List<Course> availableCourse() {
        return courserepo.findAll();
    }

    public String addCourse(Course course) {
        courserepo.save(course);
        return "added..";
    }

    public List<CourseRegistry> enrolledStudents() {
        return courseRegistryRepo.findAll();
    }

    public void courseregister(String name, String emailId, String coursename, String phoneno) {
        CourseRegistry courseRegistry = new CourseRegistry(name,emailId,coursename,phoneno);
        courseRegistryRepo.save(courseRegistry);
    }
}
