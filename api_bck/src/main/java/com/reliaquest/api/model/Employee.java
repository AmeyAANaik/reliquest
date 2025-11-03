package com.reliaquest.api.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Employee(@JsonProperty("id")              String id ,
                       @JsonProperty("employee_name")   String name ,
                       @JsonProperty("employee_salary") Double salary ,
                       @JsonProperty("employee_age")    Integer age ,
                       @JsonProperty("employee_email")  String email) { }
