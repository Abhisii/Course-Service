package com.project.course_service.services;

import com.project.course_service.dto.CourseRequestDTO;
import com.project.course_service.dto.CourseResponseDTO;
import com.project.course_service.dto.LessonRequestDTO;
import com.project.course_service.entity.Course;
import com.project.course_service.entity.Lesson;

import java.util.List;

public interface CourseService {

    CourseResponseDTO createCourse(CourseRequestDTO course);

    Course getCourse(Long id);

    List<Course> getByCategory(String category);

    CourseResponseDTO addLesson(Long courseId, LessonRequestDTO lesson);

    Course addInstructor(Long courseId, Long instructorId);
}
