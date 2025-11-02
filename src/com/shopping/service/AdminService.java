package com.shopping.service;

import java.util.Scanner;

public class AdminService {
    Scanner sc = new Scanner(System.in);
    Product_Service product_Service = new Product_Service();

    public void adminlogin() {
        System.out.println("Enter Admin Email ID");
        String emailID = sc.next();

        System.out.println("Enter Admin Password");
        String password = sc.next();

        if (emailID.equalsIgnoreCase("dinga@gmail.com") && password.equalsIgnoreCase("1234")) {
            System.out.println("Enter \n1. To Insert Product Details \n2. To Insert Product Based On Brand");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Insert Product Details");
                    product_Service.storeProductDetails();
                    break;

                case 2:
                   System.out.println("To Insert Product Based On Brand");
                   product_Service.storeProductDetails();

                  
                    break;

                default:
                    System.out.println("Invalid Request");
                    break;
            }
        } 
        else
        {
            System.out.println("Invalid Admin Credentials");
        }
    }
}
