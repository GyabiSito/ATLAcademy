package com.example.demo.fixjsonformatter.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class University {
    @JsonProperty("Semester")
    String semester;
    @JsonProperty("Department")
    String department;
    @JsonProperty("Courses")
    List<Course> coursesList;
}
