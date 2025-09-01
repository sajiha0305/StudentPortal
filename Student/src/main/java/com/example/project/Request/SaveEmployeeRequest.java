package com.example.project.Request;

public class SaveEmployeeRequest {
	private String name;
	private String department;
	private String designation;
	private String email;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public SaveEmployeeRequest(Long id, String name, String department, String designation, String email) {
		super();
		this.name = name;
		this.department = department;
		this.designation = designation;
		this.email = email;
	}
	public SaveEmployeeRequest() {
		
	}
	

}
