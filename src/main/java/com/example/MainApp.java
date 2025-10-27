package com.example;

import com.example.config.AppConfig;
import com.example.controller.UserController;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        UserController userController = context.getBean(UserController.class);

        Scanner sc = new Scanner(System.in);
        int flag = 0;

        while (flag == 0) {
            System.out.println("\n==== MENU ====");
            System.out.println("1. Add User");
            System.out.println("2. List All Users");
            System.out.println("3. Exit Application");
            System.out.print("Enter your choice: ");

            int n = Integer.parseInt(sc.nextLine());

            switch (n) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    userController.createUSer(name);
                    break;

                case 2:
                    userController.listUser();
                    break;

                case 3:
                    System.out.println("Closing application...");
                    flag = 1;
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }

        sc.close();
    }
}
