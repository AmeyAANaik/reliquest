package com.reliaquest.api.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.reliaquest.api.model.enums.Status;

import java.util.List;


public record ApiResponse <T>(
    @JsonProperty("data") List<Employee> data,
    @JsonProperty("status") Status status){}
