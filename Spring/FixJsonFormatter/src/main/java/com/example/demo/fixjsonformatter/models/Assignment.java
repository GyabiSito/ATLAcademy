package com.example.demo.fixjsonformatter.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class Assignment {

    @JsonProperty("AssignmentId")
    private String assignmentId;

    @JsonProperty("Title")
    private String title;

    @JsonProperty("Grade")
    private String grade;


}
