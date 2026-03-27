package com.example.course.regitration.repository;

import com.example.course.regitration.model.CourseRegistry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface courseRegistryRepo extends JpaRepository<CourseRegistry,Integer> {

}
