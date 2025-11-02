package com.shopping.dto;

import java.sql.Date;

public class product_details 
{
	public int Product_id;
	public String Product_Name;
	public String Product_Brand;
	public double Product_Price;
	public Date Product_M_F_Date;
	public Date Product_Ex_Date;
	public int Product_Quantity;
	public String Product_Category;
	public double Product_Discount;
	
	public product_details()
	{
		
	}

	public product_details(int product_id, String product_Name, String product_Brand, double product_Price,
			Date product_M_F_Date, Date product_Ex_Date, int product_Quantity, String product_Category,
			double product_Discount) {
		Product_id = product_id;
		Product_Name = product_Name;
		Product_Brand = product_Brand;
		Product_Price = product_Price;
		Product_M_F_Date = product_M_F_Date;
		Product_Ex_Date = product_Ex_Date;
		Product_Quantity = product_Quantity;
		Product_Category = product_Category;
		Product_Discount = product_Discount;
	}

	public int getProduct_id() {
		return Product_id;
	}

	public void setProduct_id(int product_id) {
		this.Product_id = product_id;
	}

	public String getProduct_Name() {
		return Product_Name;
	}

	public void setProduct_Name(String product_Name) {
		Product_Name = product_Name;
	}

	public String getProduct_Brand() {
		return Product_Brand;
	}

	public void setProduct_Brand(String product_Brand) {
		Product_Brand = product_Brand;
	}

	public double getProduct_Price() {
		return Product_Price;
	}

	public void setProduct_Price(double product_Price) 
	{
		Product_Price = product_Price;
	}

	public Date getProduct_M_F_Date() {
		return Product_M_F_Date;
	}

	public void setProduct_M_F_Date(Date product_M_F_Date) {
		Product_M_F_Date = product_M_F_Date;
	}

	public Date getProduct_Ex_Date() {
		return Product_Ex_Date;
	}

	public void setProduct_Ex_Date(Date product_Ex_Date) {
		Product_Ex_Date = product_Ex_Date;
	}

	public int getProduct_Quantity() {
		return Product_Quantity;
	}

	public void setProduct_Quantity(int productQuantity) {
		Product_Quantity = productQuantity;
	}

	public String getProduct_Category() {
		return Product_Category;
	}

	public void setProduct_Category(String product_Category) {
		Product_Category = product_Category;
	}

	public double getProduct_Discount() {
		return Product_Discount;
	}

	public void setProduct_Discount(double product_Discount) {
		Product_Discount = product_Discount;
	}
	
	
	  @Override
	    public String toString() {
	        return "ProductDetails [id=" + Product_id + ", name=" + Product_Name + ", brand=" + Product_Brand + ", price=" + Product_Price + "]";
	  }
	

}
