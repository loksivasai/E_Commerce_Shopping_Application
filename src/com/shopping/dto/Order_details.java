package com.shopping.dto;

public class Order_details 
{
	private int Order_id;
	private int Customer_id;
	private int Product_id;
	private String Product_Quantity;
	private String Order_Address;
	private String Order_Date;
	
	public Order_details()
	{
		
	}

	public Order_details(int order_id, int customer_id, int product_id, String product_Quantity, String order_Address,
			String order_Date) {
		super();
		Order_id = order_id;
		Customer_id = customer_id;
		Product_id = product_id;
		Product_Quantity = product_Quantity;
		Order_Address = order_Address;
		Order_Date = order_Date;
	}

	public int getOrder_id() {
		return Order_id;
	}

	public void setOrder_id(int order_id) {
		Order_id = order_id;
	}

	public int getCustomer_id() {
		return Customer_id;
	}

	public void setCustomer_id(int customer_id) {
		Customer_id = customer_id;
	}

	public int getProduct_id() {
		return Product_id;
	}

	public void setProduct_id(int product_id) {
		Product_id = product_id;
	}

	public String getProduct_Quantity() {
		return Product_Quantity;
	}

	public void setProduct_Quantity(String product_Quantity) {
		Product_Quantity = product_Quantity;
	}

	public String getOrder_Address() {
		return Order_Address;
	}

	public void setOrder_Address(String order_Address) {
		Order_Address = order_Address;
	}

	public String getOrder_Date() {
		return Order_Date;
	}

	public void setOrder_Date(String order_Date) {
		Order_Date = order_Date;
	}
	
	public String toString()
	{
		return "order_id:"+getOrder_id()+"Customer_id:"+getCustomer_id()+"Product_id:"+getProduct_id()+
				"Product_quantity:"+getProduct_Quantity()+"order_address:"+getOrder_Address()+"Order_date:"+getOrder_Date();
	}
  
	public void display()
	{
		System.out.println("order_id:"+getOrder_id());
		System.out.println("Customer_id:"+getCustomer_id());
		System.out.println("Product_id:"+getProduct_id());
		System.out.println("Product_quantity:"+getProduct_Quantity());
		System.out.println("order_address:"+getOrder_Address());
		System.out.println("Order_date:"+getOrder_Date());
	}
}
