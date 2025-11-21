package com.learn.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.learn.bean.AccountBean;

import jakarta.servlet.RequestDispatcher;

public class RegisterDao {
	public int setAccountBean(AccountBean accountBean) {
		try{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydatabase", "root", "admin");
			try{
				PreparedStatement ps = connection.prepareStatement(
						
					    "INSERT INTO userLists (userName, password, email) VALUES (?, ?, ?)"
					);

					ps.setString(1, accountBean.getUserName());
					ps.setString(2, accountBean.getPassword());
					ps.setString(3, accountBean.getEmail());
					return ps.executeUpdate();
			

					
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		}catch(Exception e) {
			e.printStackTrace();
		}	
	    return 0;	
	}

}
