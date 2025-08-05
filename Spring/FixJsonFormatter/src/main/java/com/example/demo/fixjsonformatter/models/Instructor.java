package com.example.demo.fixjsonformatter.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Instructor {

    @JsonProperty("Name")
    private String name;

    @JsonProperty("Email")
    private String email;
}
