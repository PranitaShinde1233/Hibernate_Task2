package com.frontend;

import java.util.List;

import com.controller.UserController;
import com.entity.Employee;

public class Main {
	public static void main(String[] args) {

		UserController controller = new UserController();
		List<String> list = controller.getAllEmpNames();

		System.out.println(list);
	}

}
