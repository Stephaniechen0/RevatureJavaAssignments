package com.cts.repository;

import com.cts.model.Employee;

public interface EmployeeDAO {
	Employee[] findAllEmployees();
	void saveEmployee(Employee emp);
}
