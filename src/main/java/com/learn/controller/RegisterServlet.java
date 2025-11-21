package com.learn.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


import com.learn.bean.AccountBean;
import com.learn.service.RegisterService;
import com.learn.util.AccountUtil;
import com.learn.util.RegisterUtil;

import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private RegisterService registerService = new RegisterService();

    /**
     * Default constructor. 
     */
    public RegisterServlet() {
        // TODO Auto-generated constructor stub
    }

	
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String error = RegisterUtil.validateRegistrationRequest(request);
		if (error != null) {
			request.getRequestDispatcher("register.jsp").forward(request,  response);
		}
		//HttpSession session = request.getSession();
		AccountBean accountBean = new AccountBean();
		accountBean.setUserName(request.getParameter("userName"));
		accountBean.setPassword(request.getParameter("password"));
		accountBean.setEmail(request.getParameter("email"));
		
		if (registerService.register(accountBean) > 0) {
			request.getRequestDispatcher("login.jsp").forward(request, response);
		} else {
		   request.getRequestDispatcher("register.jsp").forward(request,  response);
		}

	}
}
