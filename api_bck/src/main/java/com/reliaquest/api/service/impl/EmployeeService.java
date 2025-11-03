package com.reliaquest.api.service.impl;

import com.reliaquest.api.model.Employee;
import com.reliaquest.api.repository.EmployeeRepository;
import java.util.List;
import com.reliaquest.api.utility.ResponseUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public ResponseEntity<List<Employee>> getAllEmployees() {
             return ResponseUtils.convert( employeeRepository.getAllEmployees());
    }
}
