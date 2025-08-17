package com.frontend;

import com.controller.UserController;

public class getTopEmployee {
	public static void main(String[] args) {
		UserController controller = new UserController();
		controller.getTopEmployees();
	}

}
