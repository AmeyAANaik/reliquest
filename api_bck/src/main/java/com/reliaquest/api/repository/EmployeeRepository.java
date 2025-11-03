package com.reliaquest.api.repository;


import com.reliaquest.api.model.ApiResponse;
import com.reliaquest.api.model.Employee;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;


@FeignClient(name = "Employee" , url = "http://localhost:8112/api")
public interface EmployeeRepository {

    @GetMapping("/v1/employee")
    ApiResponse<List<Employee>> getAllEmployees();
}
