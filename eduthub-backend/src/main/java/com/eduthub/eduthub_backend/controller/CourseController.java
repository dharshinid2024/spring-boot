package com.eduthub.eduthub_backend.controller;

import com.eduthub.eduthub_backend.component.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {
    @Autowired // dependency - injection
    CourseService courseService;

    public CourseController(CourseService courseservice){
        this.courseService = courseService;
    }
    @GetMapping("get-course")
    public String getCourse(){
        return courseService.getCourse();
    }


}
