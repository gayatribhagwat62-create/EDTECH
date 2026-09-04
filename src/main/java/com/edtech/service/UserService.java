package com.edtech.service;

import com.edtech.dao.UserDAO;
import com.edtech.model.User;

public class UserService {

    private UserDAO userDAO;

    public UserService() {
        userDAO = new UserDAO();
    }

    // Register User
    public boolean registerUser(User user) {

        if (user == null) {
            return false;
        }

        if (user.getName() == null || user.getName().trim().isEmpty()) {
            return false;
        }

        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            return false;
        }

        if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            return false;
        }

        return userDAO.registerUser(user);
    }

    // Login User
    public User loginUser(String email, String password) {

        if (email == null || email.trim().isEmpty()) {
            return null;
        }

        if (password == null || password.trim().isEmpty()) {
            return null;
        }

        return userDAO.loginUser(email, password);
    }

    // Find User By ID
    public User findUserById(int userId) {

        if (userId <= 0) {
            return null;
        }

        return userDAO.findUserById(userId);
    }

    // Update User
    public boolean updateUser(User user) {

        if (user == null || user.getUserId() <= 0) {
            return false;
        }

        return userDAO.updateUser(user);
    }
}