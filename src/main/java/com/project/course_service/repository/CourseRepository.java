package com.project.course_service.repository;

import com.project.course_service.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByCategory(String category);

    @Query(
            value = "SELECT * FROM courses WHERE duration > :duration",
            nativeQuery = true
    )
    List<Course> findLongDurationCourses(@Param("duration") int duration);

    boolean existsByTitle(String title);

}
