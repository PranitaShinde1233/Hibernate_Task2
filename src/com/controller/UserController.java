package com.controller;

import java.util.List;

import com.entity.Employee;
import com.service.userService;

public class UserController {


	public String saveEmployee(Employee employee) {
		userService service = new userService();
		return service.saveEmployee(employee);

	}

	public List<String> getAllEmpNames() {
		userService service = new userService();
		return service.getAllEmpNames();
	}

	public long getCountOfEmp() {
		userService service = new userService();
		return service.getCountOfEmp();

	}

	public List<String> getDepartments() {
		userService service = new userService();
		return service.getDepartments();
	}

	public void getCountOfDepartment() {
		userService service = new userService();
		 service.getCountOfDepartment();
	}

	public void getHighestPaidEmployee() {
		userService  service = new userService();
		service.getHighestPaidEmployee();;				
	}

	public void getLowestPaidEmployee() {
		userService service = new userService();
		service.getLowestPaidEmployee();
		
	}

	public void getCount() {
		userService service = new userService();
		service.getCount();
		
	}

	public void getAvgSalary() {
		userService service = new userService();
		service.getAvgSalary();
		
	}

	public void getTopEmployees() {
		userService service = new userService();
		service.getTopEmployees();
		
	}

	public void getEmployeeInMarketing() {
		userService service = new userService();
		service.getEmployeeInMarketing() ;
		
	}

	public void getSalaryBetween() {
		userService service = new userService();
		service.getSalaryBetween();
		
	}

	public void CheckNullSalary() {
		userService service = new userService();
		service.CheckNullSalary();
		
		
	}

	public void CheckLikeMethods() {
		userService service = new userService();
		service.CheckLikeMethods() ;
		
	}

	public void CheckSalaryExpenditure() {
		userService service = new userService();
		service.CheckSalaryExpenditure() ;
		
	}

	public void getCountLocation() {
		userService service = new userService();
		service.getCountLocation()  ;
		
	}

	public void getAvgOfDevelopment() {
		userService service = new userService();
		service.getAvgOfDevelopment();
		
	}

	public void checkEmployees() {
		userService service = new userService();
		service.checkEmployees();
		
		
	}

	public void getLowestSalary() {
		userService service = new userService();
		service.getLowestSalary();
		
		
	}

	public void getExpenditure() {
		userService service = new userService();
		service.getExpenditure();
		
	}

	public void getSalary() {
		userService service = new userService();
		service.getSalary();
	}

	public void getEmployees() {
		userService service = new userService();
		service.getEmployees();
		
	}

	

}
