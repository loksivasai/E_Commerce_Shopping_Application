package com.shopping.main;
import java.util.Scanner;

import com.shopping.dto.customer_details;
import com.shopping.dto.product_details;
import com.shopping.service.AdminService;
import com.shopping.service.CustomerService;
import com.shopping.service.PaymentService;

public class Main 
{
    public static void main(String[] args) throws InterruptedException 
    {
    	
    	CustomerService cs = new CustomerService();
    	AdminService as = new AdminService();
    	PaymentService pService = new PaymentService();
    	customer_details cd = new customer_details();
    	product_details pd = new product_details();
        Scanner sc = new Scanner(System.in);
        String choice = null;

        printWelcome();

        do {
            System.out.println("Enter");
            System.out.println("1. For Admin Login");
            System.out.println("2. For Customer Registration");
            System.out.println("3. For Customer Login");

            switch (sc.nextInt())
            {
                case 1:
                    System.out.println("Admin Login");
                    as.adminlogin();
                    break;
                case 2:
                    System.out.println("Customer Registration");
                    cs.CustomerRegitration();
                    break;
                case 3:
                    System.out.println("Customer Login");
                    cs.customerLogin();
                    cs.customerLoginOperations();
                    break;
                default:
                    System.out.println("Invalid Request");
                    continue;
            }

            System.out.println("Do You Want To Continue press (yes/no): ");
            choice = sc.next();
        }
        
        while (choice.equalsIgnoreCase("yes"));

        System.out.println("\nThank You Visit Again... 😊😊😊😊");
        sc.close();
    }

    
    private static void printWelcome() throws InterruptedException 
    {
        String welcome = "*********------ Welcome To A14_Shopping ------*********";
        for (int i = 0; i < welcome.length(); i++)
        {
            System.out.print(welcome.charAt(i));
            Thread.sleep(50); 
        }
        System.out.println("\n");
    }
}
