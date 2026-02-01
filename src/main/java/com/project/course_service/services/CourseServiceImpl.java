package com.project.course_service.services;

import com.project.course_service.dto.CourseRequestDTO;
import com.project.course_service.dto.CourseResponseDTO;
import com.project.course_service.dto.InstructorResponseDTO;
import com.project.course_service.dto.LessonRequestDTO;
import com.project.course_service.entity.Course;
import com.project.course_service.entity.Instructor;
import com.project.course_service.entity.Lesson;
import com.project.course_service.exception.CustomException;
import com.project.course_service.repository.CourseRepository;
import com.project.course_service.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class CourseServiceImpl implements CourseService {

    @Autowired
    CourseRepository courseRepo;

    @Autowired
    InstructorRepository instructorRepo;

    @Override
    public CourseResponseDTO createCourse(CourseRequestDTO request) {

        // STEP 1 — Create Course Entity
        if(courseRepo.existsByTitle(request.getTitle())){
            throw new CustomException("Course already present");
        }
        Course course = new Course();
        course.setTitle(request.getTitle());
        course.setCategory(request.getCategory());
        course.setDuration(request.getDuration());

        if(request.getLessons() != null){
            List<Lesson> ls= new ArrayList<>();
            for(String s: request.getLessons()){
                Lesson l= new Lesson();
                l.setTitle(s);
                l.setCourse(course);

                ls.add(l);
            }
            course.setLessons(ls);
        }

        Course savedData= courseRepo.save(course);
        return mapToResponseDTO(savedData);

    }

    private CourseResponseDTO mapToResponseDTO(Course course) {

        CourseResponseDTO dto = new CourseResponseDTO();

        dto.setCourseId(course.getId());
        dto.setTitle(course.getTitle());
        dto.setCategory(course.getCategory());
        dto.setDuration(course.getDuration());

        // Lessons
        if(course.getLessons() != null){
            List<String> lessonDTOs= new ArrayList<>();
            for(Lesson s: course.getLessons()) lessonDTOs.add(s.getTitle());
            dto.setLessons(lessonDTOs);
        }

        // Instructors
        if(course.getInstructors() != null){
            Set<InstructorResponseDTO> instructorDTOs = course.getInstructors()
                    .stream()
                    .map(inst -> {
                        InstructorResponseDTO i = new InstructorResponseDTO();
                        i.setId(inst.getId());
                        i.setName(inst.getName());
                        i.setExpertise(inst.getExpertise());
                        return i;
                    })
                    .collect(Collectors.toSet());

            dto.setInstructors(instructorDTOs);
        }

        return dto;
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
    public CourseResponseDTO addLesson(Long courseId, LessonRequestDTO lessonRequest) {
        // check if coureseId exist

        // STEP 1 — Fetch Course
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new CustomException("Course not found"));

        // STEP 2 — Validate request
        if (lessonRequest == null || lessonRequest.getTitle() == null || lessonRequest.getTitle().isEmpty()) {
            throw new CustomException("Lesson titles cannot be empty");
        }
        // STEP 3 — Prevent duplicates
        Set<String> existingTitles = course.getLessons()
                .stream()
                .map(lesson -> lesson.getTitle().toLowerCase())
                .collect(Collectors.toSet());

        List<Lesson> ls= new ArrayList<>();
        for (String title : lessonRequest.getTitle()) {

            if(existingTitles.contains(title.toLowerCase())){
                continue;
            }
            Lesson lesson = new Lesson();
            lesson.setTitle(title);
            lesson.setCourse(course);

            course.getLessons().add(lesson);
        }

        Course savedCourse = courseRepo.save(course);

        // STEP 5 — Return DTO
        return mapToResponseDTO(savedCourse);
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
