package com.project.course_service.controller;

import com.project.course_service.dto.ApiResponse;
import com.project.course_service.dto.CourseRequestDTO;
import com.project.course_service.dto.CourseResponseDTO;
import com.project.course_service.dto.LessonRequestDTO;
import com.project.course_service.entity.Course;
import com.project.course_service.entity.Lesson;
import com.project.course_service.exception.CustomException;
import com.project.course_service.services.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    CourseService courseService;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<CourseResponseDTO>> create(@RequestBody CourseRequestDTO course) {
        try{
            CourseResponseDTO result= courseService.createCourse(course);
            ApiResponse response= new ApiResponse(HttpStatus.CREATED.value(), "Course Created successfully", result);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            throw new CustomException("Something went wrong: ", e);
        }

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
    public ResponseEntity<ApiResponse<CourseResponseDTO>> addLesson(@PathVariable Long id, @RequestBody LessonRequestDTO lesson) {
        try{
            CourseResponseDTO result= courseService.addLesson(id, lesson);
            ApiResponse response= new ApiResponse(HttpStatus.CREATED.value(), "Lessons Created successfully", result);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            throw new CustomException("Something went wrong: ", e);
        }

    }

    @PostMapping("/{courseId}/instructors/{instructorId}")
    public ResponseEntity<Course> addInstructor(
            @PathVariable Long courseId,
            @PathVariable Long instructorId) {
        return ResponseEntity.ok(courseService.addInstructor(courseId, instructorId));
    }
}

