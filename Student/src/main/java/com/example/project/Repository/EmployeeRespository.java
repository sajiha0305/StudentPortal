package com.example.project.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


import org.springframework.stereotype.Repository;

import com.example.project.Entity.EmployeeEntity;

@Repository
public interface EmployeeRespository extends JpaRepository<EmployeeEntity, Long>{
	
	@Query(nativeQuery = true,value="SELECT * FROM public.employeedetails where id=:id;")
	EmployeeEntity searchById(Long id);


}
