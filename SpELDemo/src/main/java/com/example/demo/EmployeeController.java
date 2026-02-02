package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

	private final EmployeeService employeeService;
	
	public EmployeeController(EmployeeService employeeService)
	{
		this.employeeService=employeeService;
	}
	
	@GetMapping("/getData")
	public String print()
	{
		return "Employee name is "+employeeService.name+" salary with bonuse is "+employeeService.finalSalary;
	}
	
}
