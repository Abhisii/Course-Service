package com.project.course_service.controller;

import com.project.course_service.entity.Course;
import com.project.course_service.entity.Lesson;
import com.project.course_service.services.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    CourseService courseService;

    @PostMapping("/create")
    public ResponseEntity<Course> create(@RequestBody Course course) {
        return ResponseEntity.ok(courseService.createCourse(course));
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<Course> get(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getCourse(id));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Course>> byCategory(@PathVariable String category) {
        return ResponseEntity.ok(courseService.getByCategory(category));
    }

    @PostMapping("/{id}/lessons")
    public ResponseEntity<Course> addLesson(
            @PathVariable Long id,
            @RequestBody Lesson lesson) {
        return ResponseEntity.ok(courseService.addLesson(id, lesson));
    }

    @PostMapping("/{courseId}/instructors/{instructorId}")
    public ResponseEntity<Course> addInstructor(
            @PathVariable Long courseId,
            @PathVariable Long instructorId) {
        return ResponseEntity.ok(courseService.addInstructor(courseId, instructorId));
    }
}

