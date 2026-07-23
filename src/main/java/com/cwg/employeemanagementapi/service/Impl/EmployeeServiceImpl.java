package com.cwg.employeemanagementapi.service.Impl;

import com.cwg.employeemanagementapi.exception.DuplicateResourceException;
import com.cwg.employeemanagementapi.exception.ResourceNotFoundException;
import com.cwg.employeemanagementapi.model.Employee;
import com.cwg.employeemanagementapi.payload.EmployeeRequest;
import com.cwg.employeemanagementapi.payload.EmployeeResponse;
import com.cwg.employeemanagementapi.repository.EmployeeRepository;
import com.cwg.employeemanagementapi.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    private Employee findEmployeeOrThrow(Long id){
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
    }

    private EmployeeResponse mapToResponse(Employee employee){
        return EmployeeResponse.builder()
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .department(employee.getDepartment())
//               .id(employee.getId())
//                .email(employee.getEmail())
//                .position(employee.getPosition())
//                .salary(employee.getSalary())
//                .dateHired(LocalDate.from(employee.getDateHired()))
                .build();
    }

    @Override
    public EmployeeResponse createEmployeee(EmployeeRequest request) {
        if (employeeRepository.existsByEmail(request.getEmail())){
            throw new DuplicateResourceException(
                    "An employee with email " + request.getEmail() + " already exists"
            );
        }

        Employee employee = Employee.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .department(request.getDepartment())
                .position(request.getPosition())
                .salary(request.getSalary())
                .dateHired(request.getDateHired().atStartOfDay())
                .build();

        Employee saved = employeeRepository.save(employee);
        return mapToResponse(saved);
    }

    @Override
    public EmployeeResponse getEmployeeById(Long id) {
        Employee employee = findEmployeeOrThrow(id);
        return mapToResponse(employee);
    }

    @Override
    public List<EmployeeResponse> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public EmployeeResponse updateEmployee(Long id, EmployeeRequest request) {
        Employee employee = findEmployeeOrThrow(id);

        employeeRepository.findByEmail(request.getEmail()).ifPresent(existing -> {
            if (!existing.getId().equals(id)){
                throw new DuplicateResourceException(
                        "An employee with email " + request.getEmail() + " already exists"
                );
            }
        });

        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setDepartment(request.getDepartment());
        employee.setPosition(request.getPosition());
        employee.setSalary(request.getSalary());
        employee.setDateHired(request.getDateHired().atStartOfDay());

        Employee updated = employeeRepository.save(employee);
        return mapToResponse(updated);
    }

    @Override
    public void deleteEmployee(Long id) {
        Employee employee = findEmployeeOrThrow(id);
        employeeRepository.delete(employee);
    }

}
