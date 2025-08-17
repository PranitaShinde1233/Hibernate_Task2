package com.frontend;

import com.controller.UserController;

public class Count {

	public static void main(String[] args) {
		UserController controller = new UserController();
		long count = controller.getCountOfEmp();
		System.out.println(count);
	}
}
