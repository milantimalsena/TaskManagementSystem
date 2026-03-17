package com.example.profilemanagementsystem.controller;

import com.example.profilemanagementsystem.dao.UserDAO;
import com.example.profilemanagementsystem.model.User;

import java.util.List;

public class UserController {

    private UserDAO userDAO;

    public UserController() {
        this.userDAO = new UserDAO();
    }

    // Add a new user profile
    public boolean addUser(String name, String email, String password) {
        User user = new User(name, email, password);
        boolean result = userDAO.insertUser(user);
        if (result) {
            System.out.println("User profile added successfully!");
        } else {
            System.out.println("Failed to add user profile.");
        }
        return result;
    }

    // Show all stored user profiles
    public void showAllUsers() {
        List<User> users = userDAO.getAllUsers();
        if (users.isEmpty()) {
            System.out.println("No users found in the database.");
        } else {
            System.out.println("\n========== All User Profiles ==========");
            for (User user : users) {
                System.out.println("ID       : " + user.getId());
                System.out.println("Name     : " + user.getName());
                System.out.println("Email    : " + user.getEmail());
                System.out.println("----------------------------------------");
            }
        }
    }

    // Show a specific user by ID
    public void showUserById(int id) {
        User user = userDAO.getUserById(id);
        if (user != null) {
            System.out.println("\n========== User Profile ==========");
            System.out.println("ID       : " + user.getId());
            System.out.println("Name     : " + user.getName());
            System.out.println("Email    : " + user.getEmail());
            System.out.println("==================================");
        }
    }
}