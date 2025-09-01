package com.example.project.DTO;

public class EmployeeDTO {
	
	private String keyword;

    private Long id;
    private String name;
    private String department;
    private String designation;
    private String email;
    
    
	public EmployeeDTO(String keyword, Long id, String name, String department, String designation, String email) {
		super();
		this.keyword = keyword;
		this.id = id;
		this.name = name;
		this.department = department;
		this.designation = designation;
		this.email = email;
	}
	public EmployeeDTO() {
		super();
	}
	
	public EmployeeDTO(Long id, String name, String department, String designation, String email) {
		super();
		this.id = id;
		this.name = name;
		this.department = department;
		this.designation = designation;
		this.email = email;
	}
	public EmployeeDTO(String keyword) {
		super();
		this.keyword = keyword;
	}
	public String getKeyword() {
		return keyword;
	}
	public void setKeyword(String keyword) {
		this.keyword = keyword;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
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
    
    

}
