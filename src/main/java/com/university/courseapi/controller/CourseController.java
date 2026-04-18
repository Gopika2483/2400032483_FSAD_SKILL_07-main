package com.university.courseapi.controller;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.university.courseapi.entity.Course;
import com.university.courseapi.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    // 1. ADD COURSE (POST)
    @PostMapping
    public ResponseEntity<String> addCourse(@RequestBody Course course) {
        courseService.addCourse(course);
        return new ResponseEntity<>("Course added successfully!", HttpStatus.CREATED);
    }

    // 2. VIEW ALL (GET)
    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        List<Course> list = courseService.getAllCourses();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    // 3. UPDATE COURSE (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<String> updateCourse(@PathVariable Long id, @RequestBody Course course) {
        boolean isUpdated = courseService.updateCourse(id, course);
        if (isUpdated) {
            return new ResponseEntity<>("Course updated successfully", HttpStatus.OK);
        }
        return new ResponseEntity<>("Course not found!", HttpStatus.NOT_FOUND);
    }

    // 4. DELETE COURSE (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable Long id) {
        boolean isDeleted = courseService.deleteCourse(id);
        if (isDeleted) {
            return new ResponseEntity<>("Course deleted", HttpStatus.OK);
        }
        return new ResponseEntity<>("Invalid Course ID", HttpStatus.BAD_REQUEST);
    }

    // 5. SEARCH BY TITLE
    @GetMapping("/search/{title}")
    public ResponseEntity<Object> searchByTitle(@PathVariable String title) {
        List<Course> results = courseService.searchByTitle(title);
        if (results.isEmpty()) {
            return new ResponseEntity<>("No course found with title: " + title, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(results, HttpStatus.OK);
    }
}