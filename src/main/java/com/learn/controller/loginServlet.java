package com.learn.controller;

import java.io.IOException;

import com.learn.bean.AccountBean;
import com.learn.service.AccountService;
import com.learn.util.AccountUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.learn.util.*;
/**
 * Servlet implementation class loginServlet
 */
@WebServlet("/login")
public class loginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
	
	
	private AccountService accountService = new AccountService();
    public loginServlet() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String error = AccountUtil.validateRequest(request);
		HttpSession session = request.getSession();
		if(error==null) {
			AccountBean accountBean = new AccountBean();
			accountBean.setUserName(request.getParameter("userName"));
			accountBean.setPassword(request.getParameter("password"));
			
			error = accountService.authenticateAndPopulateAccountBean(accountBean);
			if(error == null) {
				
				session.setAttribute("accountBean", accountBean);
				request.getRequestDispatcher("success.jsp").forward(request, response);
			}
			
			
		}
		if(error!=null) {
			session.setAttribute("error",error);
	
		request.getRequestDispatcher("login.jsp").forward(request, response);
		}
	}

}
