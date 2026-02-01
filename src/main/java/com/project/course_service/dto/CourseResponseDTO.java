package com.project.course_service.dto;


import com.project.course_service.entity.Instructor;

import java.util.List;
import java.util.Set;

public class CourseResponseDTO {

    private Long courseId;
    private String title;
    private String category;
    private Integer duration;

    // Only lesson titles needed while creating
    private List<String> lessons;

    // Client should send instructor IDs
    private Set<InstructorResponseDTO> instructors;

    // getters & setters


    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public List<String> getLessons() {
        return lessons;
    }

    public void setLessons(List<String> lessons) {
        this.lessons = lessons;
    }

    public Set<InstructorResponseDTO> getInstructors() {
        return instructors;
    }

    public void setInstructors(Set<InstructorResponseDTO> instructors) {
        this.instructors = instructors;
    }
}
