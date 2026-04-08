package com.mycompany.quickchatapp;



import java.util.Scanner;

import java.util.ArrayList;

import java.security.MessageDigest;

import java.security.NoSuchAlgorithmException;



public class QuickChatApp {



    // List to store users: firstName, lastName, username, hashedPassword, phone

    private static ArrayList<String[]> users = new ArrayList<>();



    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;



        // Preloaded user for testing login

        users.add(new String[]{"Noluthando", "Maseko", "nolu_", hashPassword("Bestie1!"), "+27679209522"});



        System.out.println("Quick Chat App start");



        // Main menu loop

        do {

            System.out.println("\n--- QUICK CHAT APP ---");

            System.out.println("1. Register");

            System.out.println("2. Login");

            System.out.println("3. Exit");

            System.out.print("Choose Option: ");

            choice = sc.nextInt();

            sc.nextLine(); // consume newline



            switch (choice) {

                case 1: // Registration

                    System.out.print("First Name: ");

                    String firstName = sc.nextLine();

                    System.out.print("Last Name: ");

                    String lastName = sc.nextLine();

                    System.out.print("Username: ");

                    String username = sc.nextLine();



                    // Check if username already exists

                    boolean exists = false;

                    for (String[] user : users) {

                        if (user[2].equals(username)) {

                            exists = true;

                            break;

                        }

                    }



                    if (exists) {

                        System.out.println("Username already exists. Choose another.");

                        break;

                    }



                    // Validate username rules

                    if (!username.contains("_") || username.length() > 5) {

                        System.out.println("Username must contain an underscore (_) and be max 5 characters.");

                        break;

                    }



                    System.out.print("Password: ");

                    String password = sc.nextLine();



                    // Validate password rules

                    if (password.length() < 8 || !password.matches(".*[A-Z].*")

                            || !password.matches(".*\\d.*") || !password.matches(".*[!@#$%^&*().?\":{}|<>].*")) {

                        System.out.println("Password must be at least 8 characters, include uppercase, number, special char.");

                        break;

                    }



                    System.out.print("Phone (e.g. +27831111111): ");

                    String phone = sc.nextLine();



                    // Check if phone already exists

                    boolean phoneExists = false;

                    for (String[] user : users) {

                        if (user[4].equals(phone)) {

                            phoneExists = true;

                            break;

                        }

                    }

                    if (phoneExists) {

                        System.out.println("Phone number already registered.");

                        break;

                    }



                    // Validate SA phone number format

                    if (!phone.matches("\\+27[6-8][0-9]{8}")) {

                        System.out.println("Invalid SA phone number format.");

                        break;

                    }



                    // Add new user with hashed password

                    users.add(new String[]{firstName, lastName, username, hashPassword(password), phone});

                    System.out.println("User successfully registered!");

                    break;



                case 2: // Login

                    System.out.print("Enter username: ");

                    String loginUser = sc.nextLine();

                    System.out.print("Enter password: ");

                    String loginPass = sc.nextLine();

                    System.out.print("Enter phone: ");

                    String loginPhone = sc.nextLine();



                    boolean loggedIn = false;

                    for (String[] user : users) {

                        if (user[2].equals(loginUser)

                                && user[3].equals(hashPassword(loginPass))

                                && user[4].equals(loginPhone)) {

                            System.out.println("Login successful! Welcome " + user[0] + "!");

                            loggedIn = true;

                            break;

                        }

                    }

                    if (!loggedIn) {

                        System.out.println("Login failed. Check username/password/phone.");

                    }

                    break;



                case 3: // Exit

                    System.out.println("Exiting... Goodbye!");

                    break;



                default: // Invalid menu option

                    System.out.println("Invalid option. Try again.");

                    break;

            }



        } while (choice != 3);



        sc.close();

    }



    // Method to hash password using SHA-256 for security

    private static String hashPassword(String password) {

        try {

            MessageDigest md = MessageDigest.getInstance("SHA-256");

            byte[] hash = md.digest(password.getBytes());

            StringBuilder sb = new StringBuilder();

            for (byte b : hash) {

                sb.append(String.format("%02x", b));

            }

            return sb.toString();

        } catch (NoSuchAlgorithmException e) {

            System.out.println("Error hashing password");

            return password; // fallback, should not happen

        }

    }

}

