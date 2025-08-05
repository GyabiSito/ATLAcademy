package com.example.demo.fixjsonformatter.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class UniversityResponse {

    @JsonProperty("University")
    private University university;
}
