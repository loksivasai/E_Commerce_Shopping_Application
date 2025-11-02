package com.shopping.service;

import java.util.List;
import java.util.Scanner;

import com.shopping.dao.CartDAO;
import com.shopping.dao.CustomerDAO;
import com.shopping.dao.ProductDAO;
import com.shopping.dto.admin_details;
import com.shopping.dto.cart_details;
import com.shopping.dto.customer_details;
import com.shopping.dto.payment_details;
import com.shopping.dto.product_details;
import com.shoppping.execption.CustomerDataInvalidException;

public class CustomerService 
{
	 customer_details customerdetails = new customer_details();
	 Product_Service product_Service=new Product_Service();
	 CartService cartservices = new CartService();
	 ProductDAO productDao= new ProductDAO();
	 PaymentService ps = new PaymentService();
	 customer_details customer;
	Scanner sc= new Scanner(System.in);
	public void CustomerRegitration() 
	{
		int customerid;
		
		List<customer_details>listofcustomer = CustomerDAO.selectAllCustomerDetails();
		System.out.println("Enter customer Name");
		String cname=sc.next();
		
		System.out.println("Enter customer Email id");
		while(true)
		{
		String cemailid=sc.next();
		try
		{
			 long emailidcount = listofcustomer.stream().filter((customer) -> customer.getCustomer_Email_id().equals(cemailid)).count();
		      
			 if(emailidcount > 0)
		      {
		    	  throw new CustomerDataInvalidException("Email ID Already Existed");
		      }
			if(!cemailid.contains("@gmail.com"))
			{
				throw new CustomerDataInvalidException("Invalid Emailid");
			}
			 
			customerdetails.setCustomer_Email_id(cemailid);
          break;
		}
		catch (CustomerDataInvalidException e)
		{
			System.err.println(e.getException());
			System.err.flush();
			System.out.println("Re-Enter Customer Email ID");
		}
		}
		
		System.out.println("Enter Customer Mobile Number");
		while(true)
		{
		long cmobilenumber=sc.nextLong();
		
		try
		{
			long mobilecount = listofcustomer.stream().filter((customer)-> customer.getCustomer_Mobile_Number() == cmobilenumber).count();


			if(mobilecount > 0)
			{
				throw new CustomerDataInvalidException("Mobile Number Already Existed");
			}
		
	     if(!(cmobilenumber >= 6000000000l && cmobilenumber <= 9999999999l))
		{
			throw new CustomerDataInvalidException("Invalid mobile number.");	
		}
	      customerdetails.setCustomer_Mobile_Number(cmobilenumber);
	        break;
		}
		
	
		catch (CustomerDataInvalidException e) {
			System.err.println(e.getException());
			System.out.println("Re-Enter Customer Mobile Number");
		}
		}
		
		System.out.println("Enter Customer Address");
		String caddress=sc.next();
		
		System.out.println("Enter Customer  Gender");
        String cgender= sc.next();
        String cpassword;
        while (true) {
          System.out.println("Enter Customer Password");
          cpassword = sc.next();

          try {
              if (cpassword.length() < 8 || !cpassword.matches(".*\\d.*")) 
              {
                  throw new CustomerDataInvalidException("Password must be at least 8 characters and contain at least 1 number.");
              }

              customerdetails.setCustomer_Password(cpassword);
              break; 

          } catch (CustomerDataInvalidException e) {
              System.err.println(e.getException());
              System.out.println("Re-Enter Customer Password");
          }
      }
	
       
        customerdetails.setCustomer_Name(cname);
     
        
        customerdetails.setCustomer_Address(caddress);
        customerdetails.setCustomer_Gender(cgender);
        customerdetails.setCustomer_Password(cpassword);
       
        
        CustomerDAO customerDAO = new CustomerDAO();
        
	if (customerDAO.insertCustomerDetails(customerdetails))
	{
		System.out.println(cname+ "Registration Successfull...");
		
	}
	else
	{
		System.err.println("Server 500");
	}
	}
	
	
	public void customerLogin()
	{
		System.out.println("Enter Customer Email ID or Mobile Number");
		String emailidormobilenumber =sc.next();
		
		System.out.println("Enter Customer Password");
		String password=sc.next();
		
		
		 customer = CustomerDAO
		            .selectCustomerDetailsByUsingEmailidOrMobileNumberAndPassword(emailidormobilenumber, password);

		    
		    if (customer != null) {
		        System.out.println("Login Successfull..");

		        
		        if (customer.getCustomer_Gender().equalsIgnoreCase("Male")) {
		            System.out.println("Hello Mr : " + customer.getCustomer_Name());
		            
		        }
		        else 
		        {
		            System.out.println("Hello Miss : " + customer.getCustomer_Name());
		        }
		    }
		        else
		        {
		        	System.err.println("Invalid Email ID and Password..");
		        }
	}
	
	public void customerLoginOperations()
	{
		System.out.println("Enter \n 1. For all product Details \n 2.For cart details \n  3.For Order details");
		switch (sc.nextInt()) {
		case 1:
			System.out.println("ALL product Details");
			List<product_details> allProduct_details = product_Service.allProductDetails();
			for(product_details products_details : allProduct_details)
			{
				System.out.println("Product Name:"+products_details.getProduct_Name());
				System.out.println("Product brand:"+products_details.getProduct_Brand());
				System.out.println("product price :"+products_details.getProduct_Price());
				System.out.println("Product category:"+products_details.getProduct_Category());
				System.out.println("product MF date:"+products_details.getProduct_M_F_Date());
				System.out.println("Product EX date:"+products_details.getProduct_M_F_Date());
				System.out.println("Product  discount:"+products_details.getProduct_Discount());
				System.out.println("---------------------------------");
				
			}
			int i=1;
			for(product_details products_details : allProduct_details) 
			{
				System.out.println("S:No :"+i++);
				System.out.println("Product Brand:"+products_details.getProduct_Name());
				System.out.println("Product brand:"+products_details.getProduct_Brand());
				System.out.println("product price :"+products_details.getProduct_Price());
				System.out.println("Product category:"+products_details.getProduct_Category());
				System.out.println("product MF date:"+products_details.getProduct_M_F_Date());
				System.out.println("Product EX date:"+products_details.getProduct_M_F_Date());
				System.out.println("Product  discount:"+products_details.getProduct_Discount());
				System.out.println("----------------------------------------------------");
				
			}
			System.out.println("Select S.No to Add to Cart Or To Buy");
			product_details products_details =allProduct_details.get(sc.nextInt()-1);
			System.out.println(products_details);
			System.out.println("Product Brand:"+products_details.getProduct_Name());
			System.out.println("Product brand:"+products_details.getProduct_Brand());
			System.out.println("product price :"+products_details.getProduct_Price());
			System.out.println("Product category:"+products_details.getProduct_Category());
			System.out.println("product MF date:"+products_details.getProduct_M_F_Date());
			System.out.println("Product EX date:"+products_details.getProduct_M_F_Date());
			System.out.println("Product  discount:"+products_details.getProduct_Discount());
			System.out.println("----------------------------------------------------");
			
			
			System.out.println("select \n 1. To Add The Product To The Cart \n 2.TO Buy");
			switch (sc.nextInt()) 
			{
			case 1:
				  System.out.println("ADD The Product to the Cart");
				  System.out.println("Enter the Product Quantity..");
				  int quantity=sc.nextInt();
				  cart_details cart_details = new cart_details();
				  cart_details.setCart_id(customer.getCustomerid());
				  cart_details.setProduct_id(products_details.getProduct_id());
				  cart_details.setProduct_Quantity(quantity);
				  cartservices.addCartDetails(cart_details);
				  
				break;
			case 2:
			    System.out.println("TO BUY");
			    System.out.println("Enter The Product Quantity");
			    int buyQuantity = sc.nextInt();

			    double totalPrice = products_details.getProduct_Price() * buyQuantity;
			    double totalDiscount = (products_details.getProduct_Discount() / 100.0) * totalPrice;
			    double finalAmount = totalPrice - totalDiscount;

			    System.out.println("Product Name :" + products_details.getProduct_Name());
			    System.out.println("Product Brand :" + products_details.getProduct_Brand());
			    System.out.println("Product Price :" + products_details.getProduct_Price());
			    System.out.println("Product Category :" + products_details.getProduct_Category());
			    System.out.println("Total Price :" + totalPrice);
			    System.out.println("Total Discount :" + totalDiscount);
			    System.out.println("Total Amount Should Pay :" + finalAmount);
			    
			    System.out.println("Do You Want To Continue 🙂🙂🙂 Enter Yes/No");

			    String confirm = sc.next();
			    if (confirm.equalsIgnoreCase("Yes")) {
			      
			        System.out.println("Select Payment Option:");
			        System.out.println("1. UPI");
			        System.out.println("2. Debit Card");
			        System.out.println("3. Credit Card");
			        System.out.println("4. Cash On Delivery");
			        System.out.println("5.EMI");
			    
			        int paymentchoice = sc.nextInt();
			    ps.paymentProcessDetails(customer.getCustomerid(), 
			    		finalAmount, products_details.getProduct_id(),paymentchoice);
	
			    }
			    else
			    {
			    	System.out.println("Order  Cancelled");
			    }
			    
			
			}
			break;
			
		case 2:
			System.out.println("Cart details");
			break;
			
		case 3:
			System.out.println("Order Details");
			break; 
			
		default:
			break;
		}
		
	}
	
}

