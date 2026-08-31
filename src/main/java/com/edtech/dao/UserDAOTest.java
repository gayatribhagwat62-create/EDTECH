package com.edtech.dao;

import com.edtech.model.User;

public class UserDAOTest {
	public static void main(String[] args) {

	    UserDAO userDAO = new UserDAO();

	    User user = userDAO.loginUser(
	        "teststudent@gmail.com",
	        "123456"
	    );

	    if (user != null) {

	        System.out.println("Login successful!");
	        System.out.println("User ID: " + user.getUserId());
	        System.out.println("Name: " + user.getName());
	        System.out.println("Email: " + user.getEmail());
	        System.out.println("Role: " + user.getRole());

	    } else {

	        System.out.println("Invalid email or password!");

	    }
	}
}