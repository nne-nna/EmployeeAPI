package com.cwg.employeemanagementapi.controller;

import com.cwg.employeemanagementapi.payload.ApiResponse;
import com.cwg.employeemanagementapi.payload.EmployeeRequest;
import com.cwg.employeemanagementapi.payload.EmployeeResponse;
import com.cwg.employeemanagementapi.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeResponse>> createEmployee(@Valid @RequestBody EmployeeRequest request) {
        EmployeeResponse response = employeeService.createEmployeee(request);
        ApiResponse<EmployeeResponse> body = ApiResponse.of(
                HttpStatus.CREATED.value(), "Employee created successfully", response);
        return new ResponseEntity<>(body, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<EmployeeResponse>>> getAllEmployees() {
        List<EmployeeResponse> employees = employeeService.getAllEmployees();
        ApiResponse<List<EmployeeResponse>> body = ApiResponse.of(
                HttpStatus.OK.value(), "Employees retrieved successfully", employees);
        return ResponseEntity.ok(body);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponse>> getEmployeeById(@PathVariable Long id){
        EmployeeResponse response = employeeService.getEmployeeById(id);
        ApiResponse<EmployeeResponse> body = ApiResponse.of(
          HttpStatus.OK.value(), "Employee retrieved successfully", response
        );

        return ResponseEntity.ok(body);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponse>> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequest request)
    {
        EmployeeResponse response = employeeService.updateEmployee(id, request);
        ApiResponse<EmployeeResponse> body = ApiResponse.of(
                HttpStatus.OK.value(), "Employee updated successfully", response
        );
        return ResponseEntity.ok(body);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteEmployee(@PathVariable Long id){
        employeeService.deleteEmployee(id);
        ApiResponse<Void> body = ApiResponse.of(
                HttpStatus.OK.value(), "Employee deleted successfully", null
        );
        return ResponseEntity.ok(body);
    }
}
