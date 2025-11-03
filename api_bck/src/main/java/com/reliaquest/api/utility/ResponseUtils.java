package com.reliaquest.api.utility;

import com.reliaquest.api.model.ApiResponse;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.enums.Status;
import com.reliaquest.api.model.request.EmployeeRequest;
import com.reliaquest.api.model.response.Response;
import org.springframework.http.ResponseEntity;

import java.util.List;

public class  ResponseUtils {


     public static ResponseEntity<List<EmployeeRequest>> convert(ApiResponse<List<Employee>> allEmployees) {
               return ResponseEntity.ok(new Response( allEmployees.data().stream().map(Employee obj -> {return new EmployeeRequest()} ).toList()
                       ,Status.fromCode(0) ));
     }
 }
