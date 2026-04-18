package com.university.courseapi.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.university.courseapi.entity.Course;

@Service
public class CourseService {
    
    // Temporary in-memory database
    private List<Course> courseList = new ArrayList<>();

    // GET ALL
    public List<Course> getAllCourses() {
        return courseList;
    }

    // GET BY ID
    public Optional<Course> getCourseById(Long id) {
        return courseList.stream()
                .filter(course -> course.getCourseId().equals(id))
                .findFirst();
    }

    // ADD
    public void addCourse(Course course) {
        courseList.add(course);
    }

    // UPDATE
    public boolean updateCourse(Long id, Course updatedCourse) {
        for (int i = 0; i < courseList.size(); i++) {
            if (courseList.get(i).getCourseId().equals(id)) {
                courseList.set(i, updatedCourse);
                return true;
            }
        }
        return false;
    }

    // DELETE
    public boolean deleteCourse(Long id) {
        return courseList.removeIf(course -> course.getCourseId().equals(id));
    }

    // SEARCH BY TITLE
    public List<Course> searchByTitle(String title) {
        return courseList.stream()
                .filter(c -> c.getTitle().equalsIgnoreCase(title))
                .collect(Collectors.toList());
    }
}