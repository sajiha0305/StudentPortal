package com.example.project.BL;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.project.BaseUIWrapper.BaseUIResponse;
import com.example.project.DTO.EmployeeDTO;
import com.example.project.FactoryDO.EmployeeFactoryDo;
import com.example.project.Request.EmployeeRequest;
import com.example.project.Request.SaveEmployeeRequest;
import com.example.project.Response.EmployeeResponse;
import com.example.project.Response.SaveEmployeeResponse;

@Component
public class EmployeeService {
	
	@Autowired
	private EmployeeFactoryDo employeeDoFactory;
	
	public BaseUIResponse<EmployeeResponse> searchEmployees(EmployeeRequest request){
		
		
		EmployeeDTO employeeDto=employeeDoFactory.searchEmployee(request);	
		
		EmployeeResponse employeeResponse=new EmployeeResponse();
		
		employeeResponse.setDepartment(employeeDto.getDepartment());
		employeeResponse.setDesignation(employeeDto.getDesignation());
		employeeResponse.setEmail(employeeDto.getEmail());
		employeeResponse.setId(employeeDto.getId());
		employeeResponse.setName(employeeDto.getName());
		
		BaseUIResponse<EmployeeResponse> uiResponse=new BaseUIResponse<>();
		uiResponse.setResponsePayload(employeeResponse);
		return uiResponse;
	
	}

	public BaseUIResponse<SaveEmployeeResponse> saveEmployee(SaveEmployeeRequest saveEmployeeRequest) {
		
		EmployeeDTO employeeDto=new EmployeeDTO();
		
		if(saveEmployeeRequest.getDepartment()!=null)
			employeeDto.setDepartment(saveEmployeeRequest.getDepartment());
		if(saveEmployeeRequest.getDesignation()!=null)
			employeeDto.setDesignation(saveEmployeeRequest.getDesignation());
		if(saveEmployeeRequest.getName()!=null)
			employeeDto.setName(saveEmployeeRequest.getName());
		if(saveEmployeeRequest.getEmail()!=null)
			employeeDto.setEmail(saveEmployeeRequest.getEmail());
		
		SaveEmployeeResponse saveEmployeeResponse=employeeDoFactory.saveEmployeedetails(employeeDto);
		
		BaseUIResponse<SaveEmployeeResponse> uiResponse=new BaseUIResponse<>();
		uiResponse.setResponsePayload(saveEmployeeResponse);
		return uiResponse;
	}

}
