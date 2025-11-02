package com.shopping.service;

import java.time.LocalDate;
import java.util.Scanner;

import com.shopping.dto.payment_details;

public class PaymentService 
{
	Scanner sc = new Scanner(System.in);
	public payment_details paymentProcessDetails(int customerID,double amount,int pid,int paymentChoice)
	{
		payment_details payment = new payment_details();
	    payment.setCustomer_id(customerID);
	    payment.setPayment_Date(LocalDate.now());
	    payment.setPayment_id(pid);
	    payment.setPayment_Amount(amount);
	    
	    
		switch (paymentChoice) {
		case 1:
			 payment.setPayment_Type("UPI");
			 payment.setPayment_Status("payment sucess");
			
			break;
			
         case 2:
        	 payment.setPayment_Type("Cash ON delivery");
        	 payment.setPayment_Status(" under processing");
			
			break;
         case 3:
        	 payment.setPayment_Type("Debit card");
        	 payment.setPayment_Status("payment sucess");
        	 
        	 
        	 break;
         case 4:
        	 payment.setPayment_Type("Net Banking ");
        	 payment.setPayment_Status("Payment sucess");
        	 
        	 
        	 break;
         case 5:
        	 payment.setPayment_Type("EMI");
        	 payment.setPayment_Status("Under processing");
        	 
        	 break;
	    
        	 

		default:
			System.out.println("Invalid payment options");
			
		}
	   
		 System.out.println("----- Payment Details -----");
	        System.out.println("Customer ID : " + payment.getCustomer_id());
	        System.out.println("Payment ID  : " + payment.getPayment_id());
	        System.out.println("Amount      : " + payment.getPayment_Amount());
	        System.out.println("Type        : " + payment.getPayment_Type());
	        System.out.println("Status      : " + payment.getPayment_Status());
	        System.out.println("Date        : " + payment.getPayment_Date());
	   
	        System.out.println(payment.toString());
	        return payment;
	}

}
