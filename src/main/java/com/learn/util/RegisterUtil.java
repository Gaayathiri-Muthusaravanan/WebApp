package com.learn.util;

import jakarta.servlet.http.HttpServletRequest;

public class RegisterUtil {
	public static String validateRegistrationRequest(HttpServletRequest request) {
		String userName = request.getParameter("userName");
		String password = request.getParameter("password");
		String email = request.getParameter("email");
		
		if(userName.isBlank() || password.isBlank() || email.isBlank()) {
			return "Username, password and email should not be blank";
		}
		return null;
	}

}
