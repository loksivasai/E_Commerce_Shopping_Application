package com.shopping.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.shopping.dto.cart_details;
import com.shopping.util.JDBCConnection;

public class CartDAO
{
	private static final String insert="insert into cart_details(Product_id, Customer_id, Product_Quantity)values(?,?,?)";
	public boolean insertCartDetails(cart_details cart_detailss)
	{
	try {
		Connection connection=	JDBCConnection.forMySQLConnection();
		
		PreparedStatement preparedStatement  = connection.prepareStatement(insert);
		
		preparedStatement.setInt(1, cart_detailss.getCustomer_id());
		preparedStatement.setInt(2, cart_detailss.getProduct_id());
		preparedStatement.setInt(3, cart_detailss.getProduct_Quantity());
		
		int  result = preparedStatement.executeUpdate();
		if(result!=0)
		{
			return true;
		}
		else
		{
			return false;
		}
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return false;
		
		
	}

}
