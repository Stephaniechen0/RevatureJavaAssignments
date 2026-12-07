package com.cts.repository;

import com.cts.model.Employee;

public class EmployeeDAOImpl implements EmployeeDAO {
	private Employee[] emps = new Employee[5];
	
	private int count = 0;
	
	@Override
	public Employee[] findAllEmployees() {
		Employee[] res = new Employee[count];
		
		for (int i = 0; i < count; i++) {
			res[i] = emps[i];
		}
		return res;
	}

	@Override
	public void saveEmployee(Employee emp) {
		if (count < emps.length) {
			emps[count] = emp;
			count++;
		} else {
			System.out.println("Employee array full.");
		}
	}
}
