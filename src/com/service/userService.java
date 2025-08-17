package com.service;

import java.time.LocalDateTime;
import java.util.List;

import com.dao.UserDao;
import com.entity.Employee;

public class userService {

	public String saveEmployee(Employee employee) {

		employee.setDateOfCreation(LocalDateTime.now());
		employee.setDateOfModification(LocalDateTime.now());
		UserDao dao = new UserDao();
		boolean check = dao.saveEmployee(employee);

		if (check) {
			return "Employee save Sucessfully";
		} else {
			return "Employee not save Sucessfully";

		}
	}

	public List<String> getAllEmpNames() {
		UserDao dao = new UserDao();
		return dao.getAllEmployee();

	}

	public long getCountOfEmp() {
		UserDao dao = new UserDao();
		return dao.getCountOfEmp();
	}

	public List<String> getDepartments() {
		UserDao dao = new UserDao();
		return dao.getDepartments();
		
	}

	public void getCountOfDepartment() {
		UserDao dao = new UserDao();
        List<Object[]> resultList = dao.getCountOfDepartment();

        for (Object[] row : resultList) {
            String department = (String) row[0];
            Number count = (Number) row[1];

            if ("Dev".equalsIgnoreCase(department)) {
                System.out.println("Dev: " + count);
            } else if ("Test".equalsIgnoreCase(department)) {
                System.out.println("Test: " + count);
            } else if ("Support".equalsIgnoreCase(department)) {
                System.out.println("Support: " + count);
            } else {
                System.out.println("Other (" + department + "): " + count);
            }
        }
    }

	public void getHighestPaidEmployee() {
		UserDao dao = new UserDao();
		dao.getHighestPaidEmployee();		
	}

	public void getLowestPaidEmployee() {
		UserDao dao = new UserDao();
		dao.getLowestPaidEmployee();		
	}

	public void getCount() {
		UserDao dao = new UserDao();
		dao.getCount();
		
	}

	public void getAvgSalary() {
		UserDao dao = new UserDao();
		dao.getAvgSalary();
		
		
	}

	public void getTopEmployees() {
		UserDao dao = new UserDao();
		dao.getTopEmployees();
		
	  }

	public void getEmployeeInMarketing() {
		UserDao dao = new UserDao();
		dao.getEmployeeInMarketing();
		
		
	}

	public void getSalaryBetween() {
		UserDao dao = new UserDao();
		dao.getSalaryBetween();
		
	}

	public void CheckNullSalary() {
		UserDao dao = new UserDao();
		dao.CheckNullSalary() ;
		
	}

	public void CheckLikeMethods() {
		UserDao dao = new UserDao();
		dao.CheckLikeMethods() ;
		
	}

	public void CheckSalaryExpenditure() {
		UserDao dao = new UserDao();
		dao.CheckSalaryExpenditure();
		
	}

	public void getCountLocation() {
		UserDao dao = new UserDao();
		dao.getCountLocation();
		
		
	}

	public void getAvgOfDevelopment() {
		UserDao dao = new UserDao();
		dao.getAvgOfDevelopment();
		
		
	}

	public void checkEmployees() {
		UserDao dao = new UserDao();
		dao.checkEmployees() ;
	}

	public void getLowestSalary() {
		UserDao dao = new UserDao();
		dao.getLowestSalary();
		
	}

	public void getExpenditure() {
		UserDao dao = new UserDao();
		dao.getExpenditure();
		
	}

	public void getSalary() {
		UserDao dao = new UserDao();
		dao.getSalary();
		
	}

	public void getEmployees() {
		UserDao dao = new UserDao();
		dao.getEmployees();
		
	}
		
	}


