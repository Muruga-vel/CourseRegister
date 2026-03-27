package com.example.course.regitration.controller;

import com.example.course.regitration.model.Course;
import com.example.course.regitration.model.CourseRegistry;
import com.example.course.regitration.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class CourseController {

  @Autowired
   CourseService courseservice;
   @GetMapping("/courses")
    public List<Course> availabeCourse(){
       return courseservice.availableCourse();
    }
    @PostMapping("/addcourses")
    public String addCourses(@RequestBody  Course course){
       return courseservice.addCourse(course);
    }
    @GetMapping("/course/enrolled")
    public List<CourseRegistry>enrolledStudents(){
       return courseservice.enrolledStudents();
    }

    @PostMapping("/course/register")
    public String courseRegister(@RequestParam ("name") String name,
                                 @RequestParam("emailId") String emailId,
                                 @RequestParam("coursename")String coursename,
                                 @RequestParam("phoneno")String phoneno){
       courseservice.courseregister(name,emailId,coursename,phoneno);
       return "Congratulation!  "  +name+ "  successfully enrolled  " +coursename+"...";

    }

}
