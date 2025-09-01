package com.example.project.Infrastructure;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.project.DTO.EmployeeDTO;
import com.example.project.Request.EmployeeRequest;
import com.example.project.Response.SaveEmployeeResponse;

@Component
public interface IInfrastructure {
	
	EmployeeDTO searchemployee(EmployeeRequest employeeRequest);
	SaveEmployeeResponse saveEmployee(EmployeeDTO employeeDto);

}
