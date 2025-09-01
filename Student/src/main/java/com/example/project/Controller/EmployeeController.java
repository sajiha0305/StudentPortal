package com.example.project.Controller;

import com.example.project.BL.EmployeeService;
import com.example.project.BaseUIWrapper.BaseUIResponse;
import com.example.project.Request.EmployeeRequest;
import com.example.project.Request.SaveEmployeeRequest;
import com.example.project.Response.EmployeeResponse;
import com.example.project.Response.SaveEmployeeResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/searchEmployee")
    public BaseUIResponse<EmployeeResponse> searchEmployee(@RequestBody EmployeeRequest request) {
    	return employeeService.searchEmployees(request);      
    }
    
    @PostMapping("/saveEmployee")
    public BaseUIResponse<SaveEmployeeResponse> saveEmployee(@RequestBody SaveEmployeeRequest saveEmployeeRequest)
    {
    	return employeeService.saveEmployee(saveEmployeeRequest);
    }
}
