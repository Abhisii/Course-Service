package com.project.course_service.services;

import com.project.course_service.entity.Course;
import com.project.course_service.entity.Instructor;
import com.project.course_service.entity.Lesson;
import com.project.course_service.repository.CourseRepository;
import com.project.course_service.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CourseServiceImpl implements CourseService {

    @Autowired
    CourseRepository courseRepo;

    @Autowired
    InstructorRepository instructorRepo;

    @Override
    public Course createCourse(Course course) {
        return courseRepo.save(course);
    }

    @Override
    public Course getCourse(Long id) {
        return courseRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }

    @Override
    public List<Course> getByCategory(String category) {
        return courseRepo.findByCategory(category);
    }

    @Override
    public Course addLesson(Long courseId, Lesson lesson) {
        Course course = getCourse(courseId);
        lesson.setCourse(course);
        course.getLessons().add(lesson);
        return courseRepo.save(course);
    }

    @Override
    public Course addInstructor(Long courseId, Long instructorId) {
        Course course = getCourse(courseId);
        Instructor instructor = instructorRepo.findById(instructorId)
                .orElseThrow(() -> new RuntimeException("Instructor not found"));

        course.getInstructors().add(instructor);
        return courseRepo.save(course);
    }
}
