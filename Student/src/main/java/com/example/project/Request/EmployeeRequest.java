package com.example.project.Request;

public class EmployeeRequest {

	private Long id;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public EmployeeRequest(Long id) {
		super();
		this.id = id;
	}

	public EmployeeRequest() {
		super();
	}
	
}
