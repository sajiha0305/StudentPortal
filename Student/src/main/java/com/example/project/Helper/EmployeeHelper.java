package com.example.project.Helper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.project.DTO.EmployeeDTO;
import com.example.project.Entity.EmployeeEntity;
import com.example.project.Repository.EmployeeRespository;
import com.example.project.Response.SaveEmployeeResponse;

@Component
public class EmployeeHelper {
	
	@Autowired
	private EmployeeRespository employeeRepository;

	public EmployeeDTO convertToEmployeeHelper(EmployeeEntity employeeEntity) {
		
		EmployeeDTO employeeDto=new EmployeeDTO();
		employeeDto.setDepartment(employeeEntity.getDepartment());
		employeeDto.setDesignation(employeeEntity.getDesignation());
		employeeDto.setEmail(employeeEntity.getEmail());
		employeeDto.setName(employeeEntity.getName());
		employeeDto.setId(employeeEntity.getId());
		return employeeDto;
		
	}

	public SaveEmployeeResponse convertToSaveEmployeeHelper(EmployeeEntity employeeEntity) {
		
		employeeRepository.save(employeeEntity);
		
		SaveEmployeeResponse saveEmployeeResponse=new SaveEmployeeResponse();
		saveEmployeeResponse.setId(employeeEntity.getId());
		return saveEmployeeResponse;
		
	}
	
	

}
