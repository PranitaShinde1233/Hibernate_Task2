package com.frontend;

import java.util.List;

import com.controller.UserController;

public class Departments {
	public static void main(String[] args) {
		UserController controller = new UserController();
	    List<String> departments = controller.getDepartments();
	    System.out.println(departments);
	    
		
		
	}

}
