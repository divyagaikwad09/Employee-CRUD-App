package com.tka.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.entity.Employee;
import com.tka.repositories.EmployeeRepository;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepository repository;

	public long addEmployee(Employee employee) {

		if (employee.getName() == null || employee.getName().isEmpty()) {
			throw new RuntimeException("Name is required ");
		}
		if (employee.getSalary() <= 0) {
			throw new RuntimeException("Salary must be > 0 ");

		}
		return repository.addEmployee(employee);
	}

	public Employee getEmployeeByID(Long id) {
		Employee employee = repository.getEmployeeByID(id);
		if (employee == null) {
			throw new RuntimeException("Employee not found.. " + id);
//			return "Invalid id";

		}

		return employee;
	}

	public List<Employee> getEmployeeAll() {

		return repository.getEmployeeAll();
	}

	public void updateEmployee(Long id, Employee newEmployee) {
		Employee oldEmployee = repository.getEmployeeByID(id);
		if (oldEmployee == null) {
			throw new RuntimeException("Employee not found.. ");
		}
		oldEmployee.setName(newEmployee.getName());
		oldEmployee.setDepartment(newEmployee.getDepartment());
		oldEmployee.setSalary(newEmployee.getSalary());

		repository.update(oldEmployee);
	}

	public void deleteEmployee(Long id) {
		Employee employee = repository.getEmployeeByID(id);

		if (employee == null) {
			throw new RuntimeException("Employee not found.. " + id);

		}

		repository.deleteEmployee(id);

	}
}
