package com.project.course_service.services;

import com.project.course_service.entity.Course;
import com.project.course_service.entity.Lesson;

import java.util.List;

public interface CourseService {

    Course createCourse(Course course);

    Course getCourse(Long id);

    List<Course> getByCategory(String category);

    Course addLesson(Long courseId, Lesson lesson);

    Course addInstructor(Long courseId, Long instructorId);
}
