package com.example.demo.fixjsonformatter.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class Course {

    @JsonProperty("CourseID")
    private String courseID;

    @JsonProperty("CourseName")
    private String courseName;

    @JsonProperty("EnrolledStudents")
    private List<Student> enrolledStudents;

    @JsonProperty("Instructor")
    private Instructor instructor;
}
