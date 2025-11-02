package com.shopping.service;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.shopping.dao.ProductDAO;
import com.shopping.dto.product_details;


public class Product_Service
{
	ProductDAO prodcuDao=new ProductDAO();
	Scanner sc = new Scanner(System.in);
	public void storeProductDetails()
	{
		List<product_details> list = new ArrayList<product_details>();
		System.out.println("Enter the brand");
		String pbrand = sc.next();
		
		System.out.println("Enter Number of products under "+pbrand+"Brand");
		int number = sc.nextInt();
		String nu[] = {"First","Secound","Third","Fourth","Fifth"};
		for(int i=0;i<=number;i++)
		{
			System.out.println("Enter " +nu[i]+ "Product Name");
			System.out.println("Enter the Product Name");
			String PName=sc.next();
		
		
		System.out.println("Enter Product Name");
		String productname=sc.next();
		
		System.out.println("Enter Product Brand");
		String ProductBrand=sc.next();
		
		System.out.println("Enter Product Price");
		double productprice=sc.nextDouble();
		
		System.out.println("Enter product M_F_Date");
		String productmfdate=sc.next();
		
		System.out.println("Enter Product E_X_Date");
		String productexdate=sc.next();
		
		System.out.println("Enter Product Quantity");
		int productQuantity = sc.nextInt();
		
		System.out.println("Enter Product Category");
		String ProductCategory =sc.next();
		
		System.out.println("Enter Product Discount");
		double ProductDiscount =sc.nextDouble();
		
		product_details product_details = new product_details();
		
		product_details.setProduct_Name(productname);
		product_details.setProduct_Brand(ProductBrand);
		product_details.setProduct_Price(productprice);
		product_details.setProduct_M_F_Date(Date.valueOf(productmfdate));
		product_details.setProduct_Ex_Date(Date.valueOf(productexdate));
		product_details.setProduct_Quantity(productQuantity);
		product_details.setProduct_Category(ProductCategory);
		product_details.setProduct_Discount(ProductDiscount);
		
		prodcuDao.insertMoreThanOneDetails(list);
		list.add(product_details);
		
	}
		
	if(prodcuDao.insertMoreThanOneDetails(list))
	{
		System.out.println("Product insert Sucessfully....");
	}
	else
	{
		System.out.println("NOT INSERTED");
	}
	
	}
		
	public List<product_details>  allProductDetails()
	{

		return ProductDAO.getAllProductDetails();
	}
		
		
		
	}


