package com.frontend;

import com.controller.UserController;

public class LastQuery {
	public static void main(String[] args) {
		UserController  controller = new UserController();
		controller.getEmployees();
	}

}
