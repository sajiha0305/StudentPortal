package com.example.project.FactoryDO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.project.DTO.EmployeeDTO;
import com.example.project.Infrastructure.IInfrastructure;
import com.example.project.Request.EmployeeRequest;
import com.example.project.Response.SaveEmployeeResponse;

@Component
public class EmployeeFactoryDo {
	
	@Autowired
	private IInfrastructure iInfrastructure;
	
	public EmployeeDTO searchEmployee(EmployeeRequest employeeRequest)
	{
		return iInfrastructure.searchemployee(employeeRequest);
	}
	
	public SaveEmployeeResponse saveEmployeedetails(EmployeeDTO employeeDto)
	{
		return iInfrastructure.saveEmployee(employeeDto);
	}
}
