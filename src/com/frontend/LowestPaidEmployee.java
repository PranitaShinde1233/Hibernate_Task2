package com.frontend;

import com.controller.UserController;

public class LowestPaidEmployee {
	public static void main(String[] args) {
		UserController controller = new UserController ();
		controller.getLowestPaidEmployee();
	}

}
