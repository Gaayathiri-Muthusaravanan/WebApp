package com.learn.service;

import com.learn.bean.AccountBean;
import com.learn.dao.AccountDao;

public class AccountService {
	
	AccountDao accountDao = new AccountDao();
	public String authenticateAndPopulateAccountBean(AccountBean accountBean)
	{
		String error = null;
		accountBean = accountDao.getAccountBean(accountBean);
		
		if(accountBean.getEmail()==null) {
			error = "Invalid Username or Password";
		}
		return error;
	}
}
