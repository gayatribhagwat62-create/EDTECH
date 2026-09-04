package com.edtech.service;

import com.edtech.model.User;

public class UserServiceTest {

    public static void main(String[] args) {

        UserService userService = new UserService();

        // Test Login
        User user = userService.loginUser(
                "teststudent@gmail.com",
                "123456"
        );

        if (user != null) {

            System.out.println("User login through Service successful!");
            System.out.println("--------------------------------------");
            System.out.println("User ID: " + user.getUserId());
            System.out.println("Name: " + user.getName());
            System.out.println("Email: " + user.getEmail());
            System.out.println("Role: " + user.getRole());

        } else {

            System.out.println("User login failed!");

        }
    }
}