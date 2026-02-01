package com.project.course_service.dto;



import java.util.List;
import java.util.Set;

public class CourseRequestDTO {

    private String title;
    private String category;
    private Integer duration;

    // Only lesson titles needed while creating
    private List<String> lessons;

    // getters & setters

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
}
