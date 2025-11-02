package com.shopping.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.naming.PartialResultException;

import com.shopping.dto.product_details;
import com.shopping.util.JDBCConnection;

public class ProductDAO
{
	 public final static  String  productinsert = " insert into product_details( Product_Name, Product_Brand, Product_Price, Product_M_F_Date, Product_Ex_Date, Product_Quantity, Product_Category, Product_Discount)values(?,?,?,?,?,?,?,?)";  
     public final static String select ="select * from product_details";
	public  boolean  insertProductDetails(product_details product_details)
	{
		
		try {
			Connection connection=JDBCConnection.forMySQLConnection();
			
			
			PreparedStatement preparedStatement =connection.prepareStatement(productinsert);
			
			preparedStatement.setString(1, product_details.getProduct_Name());
			preparedStatement.setString(2, product_details.getProduct_Brand());
			preparedStatement.setDouble(3, product_details.getProduct_Price());
			preparedStatement.setDate(4, product_details.getProduct_M_F_Date());
			preparedStatement.setDate(5, product_details.getProduct_M_F_Date());
			preparedStatement.setInt(6, product_details.getProduct_Quantity());
			preparedStatement.setString(7, product_details.getProduct_Category());
			preparedStatement.setDouble(8, product_details.getProduct_Discount());
			
			
			int result = preparedStatement.executeUpdate();
			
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
public boolean insertMoreThanOneDetails(List<product_details> listOfProducts)
{
	try {
		Connection connection =JDBCConnection.forMySQLConnection();
		
		PreparedStatement preparedStatement=connection.prepareStatement(select);
		
		for(product_details product_details :listOfProducts)
		{
			preparedStatement.setString(1, product_details.getProduct_Name());
			preparedStatement.setString(2, product_details.getProduct_Brand());
		    preparedStatement.setDouble(3, product_details.getProduct_Price());
		    preparedStatement.setDate(4, product_details.getProduct_M_F_Date());
		    preparedStatement.setDate(5, product_details.getProduct_Ex_Date());
		    preparedStatement.setInt(6, product_details.getProduct_Quantity());
		    preparedStatement.setString(7, product_details.getProduct_Category());
		    preparedStatement.setDouble(8, product_details.Product_Discount);
		    preparedStatement.setInt(9, product_details.Product_id);
		}
		
		int[] result = preparedStatement.executeBatch();
		if(result.length!=0)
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

public static List<product_details> getAllProductDetails()
{
	try {
		Connection connection = JDBCConnection.forMySQLConnection();
		
	  PreparedStatement preStatement = connection.prepareStatement(select);
	  
	  ResultSet resultset = preStatement.executeQuery();
	  List<product_details> listOfProducts = new ArrayList<product_details>();
	  
	  if(resultset.isBeforeFirst())
	  {
		  while(resultset.next())
		  {
			  product_details product_details = new product_details();
			  product_details.setProduct_id(resultset.getInt("Product_id"));
			  product_details.setProduct_Name(resultset.getString("Product_Name"));
			  product_details.setProduct_Brand(resultset.getString("Product_Brand"));
			  product_details.setProduct_Price(resultset.getDouble("Product_Price"));
			  product_details.setProduct_M_F_Date(resultset.getDate("Product_M_F_Date"));
			  product_details.setProduct_Ex_Date(resultset.getDate("Product_Ex_Date"));
			  product_details.setProduct_Quantity(resultset.getInt("Product_Quantity"));
			  product_details.setProduct_Category(resultset.getString("Product_Category"));
			  product_details.setProduct_Discount(resultset.getDouble("Product_Discount"));
			 listOfProducts.add(product_details);
		  }
		  return listOfProducts;
	  }
	  return null;
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	return null;
}



}
