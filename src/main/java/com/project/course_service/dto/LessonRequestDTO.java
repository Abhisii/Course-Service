package com.project.course_service.dto;

import java.util.List;

public class LessonRequestDTO {
    private List<String> title;

    public List<String> getTitle() {
        return title;
    }

    public void setTitle(List<String> title) {
        this.title = title;
    }
}
