package com.cwg.employeemanagementapi.payload;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeResponse {

//    private Long id;
    private String firstName;
    private String lastName;
//    private String email;
    private String department;
//    private String position;
//    private Double salary;
//    private LocalDate dateHired;

}
