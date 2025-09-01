package com.example.project.Implementation;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.project.DTO.EmployeeDTO;
import com.example.project.Entity.EmployeeEntity;
import com.example.project.Helper.EmployeeHelper;
import com.example.project.Infrastructure.IInfrastructure;
import com.example.project.Repository.EmployeeRespository;
import com.example.project.Request.EmployeeRequest;
import com.example.project.Response.SaveEmployeeResponse;

@Component
public class EmployeeImpl implements IInfrastructure{
	
	@Autowired
	private EmployeeRespository employeeRepository;
	@Autowired
	private EmployeeHelper employeeHelper;

	@Override
	public EmployeeDTO searchemployee(EmployeeRequest employeeRequest) {
		
		EmployeeEntity employeeEntity=employeeRepository.searchById(employeeRequest.getId());
		return employeeHelper.convertToEmployeeHelper(employeeEntity);	
		
	}

	@Override
	public SaveEmployeeResponse saveEmployee(EmployeeDTO employeeDto) {
		
		EmployeeEntity employeeEntity=new EmployeeEntity();
		
		employeeEntity.setDepartment(employeeDto.getDepartment());
		employeeEntity.setDesignation(employeeDto.getDesignation());
		employeeEntity.setEmail(employeeDto.getEmail());
		employeeEntity.setName(employeeDto.getName());
		
		SaveEmployeeResponse saveEmployeeResponse=employeeHelper.convertToSaveEmployeeHelper(employeeEntity);
		
		return saveEmployeeResponse;
		
	}

}
