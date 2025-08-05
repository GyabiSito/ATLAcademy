package com.example.demo.fixjsonformatter.controllers;

import com.example.demo.fixjsonformatter.models.Course;
import com.example.demo.fixjsonformatter.models.Instructor;
import com.example.demo.fixjsonformatter.models.UniversityResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
public class CourseController {

    @GetMapping("/")
    public UniversityResponse getCurso() throws JsonProcessingException {
        String json = "{}";

        ObjectMapper mapper = new ObjectMapper();
        UniversityResponse response = mapper.readValue(json, UniversityResponse.class);

        Map<String,Course> courses = new HashMap<>();
        response.getUniversity().getCoursesList().forEach(course -> {
            courses.put(course.getCourseID(),new Course());
        });


        response.getUniversity().getCoursesList().forEach(course -> {
            Course c = courses.get(course.getCourseID());
            if (course.getInstructor() != null) {
                c.setInstructor(course.getInstructor());
            }
            if (course.getCourseName() != null) {
                c.setCourseName(course.getCourseName());
            }
            if (course.getCourseID() != null) {
                c.setCourseID(course.getCourseID());
            }
            if (course.getEnrolledStudents() != null) {
                c.setEnrolledStudents(course.getEnrolledStudents());
            }
        });
        List<Course> listaFiltrada=courses.values().stream().collect(Collectors.toList());

        response.getUniversity().setCoursesList(listaFiltrada);


        return response;
    }
}
