package com.learn.util;

import jakarta.servlet.http.HttpServletRequest;

public class AccountUtil {
	public static String validateRequest(HttpServletRequest request) {
		String userName = request.getParameter("userName");
		String password = request.getParameter("password");
		
		if(userName.isBlank() || password.isBlank()) {
			return "Username and password should not be blank";
		}
		return null;
	}

}
