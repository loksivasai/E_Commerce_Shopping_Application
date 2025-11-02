package com.shopping.service;

import com.shopping.dao.CartDAO;
import com.shopping.dto.cart_details;

public class CartService 
{
	CartDAO cartDAO = new CartDAO();
	public void addCartDetails(cart_details cart_detailss) 
	{
		if(cartDAO.insertCartDetails(cart_detailss))
		{
			System.out.println("Product Added To the Cart");
		}
		else
		{
			System.err.println("Server error 500 ");
		}
		
	}

}
