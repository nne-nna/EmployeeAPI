package com.cwg.employeemanagementapi.service;

import com.cwg.employeemanagementapi.payload.EmployeeRequest;
import com.cwg.employeemanagementapi.payload.EmployeeResponse;

import java.util.List;

public interface EmployeeService {

    EmployeeResponse createEmployeee(EmployeeRequest request);
    EmployeeResponse getEmployeeById(Long id);
    List<EmployeeResponse> getAllEmployees();
    EmployeeResponse updateEmployee(Long id, EmployeeRequest request);
    void deleteEmployee(Long id);

}
