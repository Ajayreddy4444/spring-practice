package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class EmployeeService {

	@Value("${emp.name}")
	String name;
	
	@Value("#{${emp.salary}+${emp.bonus}}")
	int finalSalary;
	
}
