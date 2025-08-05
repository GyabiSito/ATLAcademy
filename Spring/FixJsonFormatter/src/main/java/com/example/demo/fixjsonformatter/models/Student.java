package com.example.demo.fixjsonformatter.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class Student {
    @JsonProperty("StudentID")
    private String studentId;

    @JsonProperty("name")
    private String name;

    @JsonProperty("Assignments")
    private List<Assignment> assignmentList;
}
