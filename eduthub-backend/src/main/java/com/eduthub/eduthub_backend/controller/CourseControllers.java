package com.eduthub.eduthub_backend.controller;

import com.eduthub.eduthub_backend.component.Course;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/courses")

public class CourseControllers {

    List<Course> courseList = new ArrayList<>();

    public CourseControllers() {
        courseList.add(new Course("CS101", "Java Programming", 4));
        courseList.add(new Course("CS102", "Data Structures", 3));
        courseList.add(new Course("CS103", "Database Management", 4));
        courseList.add(new Course("CS104", "Operating Systems", 3));
        courseList.add(new Course("CS105", "Computer Networks", 4));
    }
    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        return new ResponseEntity<>(courseList, HttpStatus.OK);
    }
    @PutMapping("query/{code}")
    public String queryCourse(@PathVariable String code) throws Exception {
        if(code.startsWith("*")){
            throw new IllegalArgumentException("It is having a special character");
        }
        else if(code.startsWith("6")){
            throw new Exception();
        }
        return code;
    }


    @GetMapping("{courseCode}")
    public ResponseEntity<Course> getCourseByCode(@PathVariable("courseCode") String courseCode) {

        for (Course course : courseList) {
            if (course.getCourseCode().equalsIgnoreCase(courseCode)) {
                return new ResponseEntity<>(course, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("{courseCode}/{subjectName}/{credits}")
    public ResponseEntity<Course> coursePathVariable(
            @PathVariable("courseCode") String courseCode,
            @PathVariable("subjectName") String subjectName,
            @PathVariable("credits") int credits) {

        Course course = new Course(courseCode, subjectName, credits);
        return new ResponseEntity<>(course, HttpStatus.OK);
    }
    @PostMapping("create")
    public ResponseEntity<Course> createCourse(@RequestBody Course course) {
        courseList.add(course);
        return new ResponseEntity<>(course, HttpStatus.CREATED);
    }

    @PutMapping("{courseCode}/update")
    public ResponseEntity<Course> updateCourse(
            @PathVariable("courseCode") String courseCode,
            @RequestBody Course newCourse) {

        for (Course course : courseList) {
            if (course.getCourseCode().equalsIgnoreCase(courseCode)) {

                course.setSubjectName(newCourse.getSubjectName());
                course.setCredits(newCourse.getCredits());

                return new ResponseEntity<>(course, HttpStatus.ACCEPTED);
            }
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("{courseCode}/delete")
    public ResponseEntity<String> deleteCourse(@PathVariable("courseCode") String courseCode) {

        for (Course course : courseList) {
            if (course.getCourseCode().equalsIgnoreCase(courseCode)) {
                courseList.remove(course);
                return new ResponseEntity<>("Course deleted successfully", HttpStatus.OK);
            }
        }
        return new ResponseEntity<>("Course not found", HttpStatus.NOT_FOUND);
    }
}
