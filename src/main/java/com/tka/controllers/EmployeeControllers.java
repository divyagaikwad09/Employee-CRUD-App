package com.tka.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tka.entity.Employee;
import com.tka.services.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeControllers {

	@Autowired
	private EmployeeService service;

	@PostMapping("/save")
	public String addEmployee(@RequestBody Employee employee) {

		return "Employee added with ID :" + service.addEmployee(employee);
	}

	@GetMapping("/get-by-id/{id}")
	public Employee getEmployeeByID(@PathVariable Long id) {
		return service.getEmployeeByID(id);
	}

	@GetMapping("/get-all")
	public List<Employee> getEmployeeAll() {
		return service.getEmployeeAll();
	}

	@PutMapping("/update/{id}")
	public String updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
		service.updateEmployee(id, employee);
		return "Employee Updated ";
	}

	@DeleteMapping("/delete/{id}")
	public String deleteEmployee(@PathVariable Long id) {
		service.deleteEmployee(id);
		return "Employee Deleted " + id;
	}

}
