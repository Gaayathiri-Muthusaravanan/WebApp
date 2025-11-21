package com.learn.service;

import com.learn.bean.AccountBean;
import com.learn.dao.RegisterDao;

public class RegisterService {
	  RegisterDao registerDao = new RegisterDao();

	    public int  register(AccountBean accountBean) {
	    	return registerDao.setAccountBean(accountBean);
	       
	    }
}
