package com.example.profilemanagementsystem.View;

import com.example.profilemanagementsystem.controller.UserController;

import java.util.Scanner;

public class MainView {

    private UserController controller;
    private Scanner scanner;

    public MainView() {
        this.controller = new UserController();
        this.scanner = new Scanner(System.in);
    }

    public void startProgram() {
        System.out.println("   Welcome to Profile Management System  ");
      

        boolean running = true;
        while (running) {
            showMenu();
            System.out.print("Enter your choice: ");
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    addUser();
                    break;
                case "2":
                    viewAllUsers();
                    break;
                case "3":
                    viewUserById();
                    break;
                case "4":
                    System.out.println("Exiting... Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1–4.");
            }
        }
        scanner.close();
    }

    
    public void showMenu() {
        System.out.println("\n------ Menu ------");
        System.out.println("1. Add User Profile");
        System.out.println("2. View All Users");
        System.out.println("3. View My Profile (by ID)");
        System.out.println("4. Exit");
        System.out.println("------------------");
    }

    // Take input and add a user
    public void addUser() {
        System.out.println("\n--- Add New User Profile ---");
        System.out.print("Enter Name     : ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Email    : ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter Password : ");
        String password = scanner.nextLine().trim();

        controller.addUser(name, email, password);
    }

    // View all users
    public void viewAllUsers() {
        controller.showAllUsers();
    }

    // View a user by ID
    public void viewUserById() {
        System.out.print("\nEnter User ID: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            controller.showUserById(id);
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID. Please enter a number.");
        }
    }

    // Main method — program starts here
    public static void main(String[] args) {
        MainView view = new MainView();
        view.startProgram();
    }
}