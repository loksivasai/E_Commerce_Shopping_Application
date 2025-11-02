package com.shopping.dto;

public class cart_details 
{
	private int Cart_id;
	private int Product_id;
	private int Customer_id;
	private  int Product_Quantity;
	
	public cart_details()
	{
		
	}

	public cart_details(int cart_id, int product_id, int customer_id, int product_Quantity) {
		
		Cart_id = cart_id;
		Product_id = product_id;
		Customer_id = customer_id;
		Product_Quantity = product_Quantity;
	}

	public int getCart_id() {
		return Cart_id;
	}

	public void setCart_id(int cart_id) {
		Cart_id = cart_id;
	}

	public int getProduct_id() {
		return Product_id;
	}

	public void setProduct_id(int product_id) {
		Product_id = product_id;
	}

	public int getCustomer_id() {
		return Customer_id;
	}

	public void setCustomer_id(int customer_id) {
		Customer_id = customer_id;
	}

	public int getProduct_Quantity() {
		return Product_Quantity;
	}

	public void setProduct_Quantity(int product_Quantity) {
		Product_Quantity = product_Quantity;
	}
	public String tostring()
	{
		return "cart_id:"+getCart_id()+"product_id:"+getProduct_id()+"Customer_id:"+getCustomer_id()+"product_quantity:"+getProduct_Quantity();
	}
	public void display()
	{
		System.out.println("cart_id:"+getCart_id());
		System.out.println("product_id:"+getProduct_id());
		System.out.println("Customer_id:"+getCustomer_id());
		System.out.println("Product_quantity:"+getProduct_Quantity());
	}
	

}
