package com.company.employeemanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.company.employeemanagement.entity.Employee;
import com.company.employeemanagement.exception.EmployeeNotFoundException;
import com.company.employeemanagement.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository repository;

	public EmployeeServiceImpl(EmployeeRepository repository) {
		this.repository = repository;
	}

	public Employee saveEmployee(Employee employee) {
		return repository.save(employee);
	}

	public List<Employee> getAllEmployees() {
		return repository.findAll();
	}

	public Employee getEmployeeById(Long id) {
		return repository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
	}

	public Employee updateEmployee(Long id, Employee employee) {
		Employee existing = getEmployeeById(id);
		existing.setName(employee.getName());
		existing.setDepartment(employee.getDepartment());
		existing.setSalary(employee.getSalary());
		return repository.save(existing);
	}

	public void deleteEmployee(Long id) {
		repository.delete(getEmployeeById(id));
	}
}
