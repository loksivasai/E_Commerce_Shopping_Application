package com.shopping.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.shopping.dto.customer_details;
import com.shopping.util.JDBCConnection;

public class CustomerDAO { 
    private static final String insert  = "INSERT INTO customer_details(Customer_Name, Customer_Email_id, Customer_Mobile_Number, Customer_Address, Customer_Gender, Customer_Password) VALUES (?,?,?,?,?,?)";    
    private static final String select_all_customer =  "SELECT * FROM customer_details";   
    private static final String customerLogin = "select * from customer_details where Customer_Email_id=? or Customer_Mobile_Number=? and Customer_Password=?";
    private static final String insertadmin="insert into admin_details (Admin_id, Admin_Email_id, Admin_Password, Admin_Role) values (?,?,?,?)";
    public boolean insertCustomerDetails(customer_details customer_details)
    {
        try {
             Connection connection=JDBCConnection.forMySQLConnection();
           
            PreparedStatement preparedstatement = connection.prepareStatement(insert);
            
            preparedstatement.setString(1, customer_details.getCustomer_Name());
            preparedstatement.setString(2, customer_details.getCustomer_Email_id());
            preparedstatement.setLong(3, customer_details.getCustomer_Mobile_Number());
            preparedstatement.setString(4, customer_details.getCustomer_Address());
            preparedstatement.setString(5, customer_details.getCustomer_Gender());
            preparedstatement.setString(6, customer_details.getCustomer_Password()); 
            
            int resultset = preparedstatement.executeUpdate();
            return resultset != 0;
            
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
   
    

    
    public static List<customer_details> selectAllCustomerDetails()
    {
        List<customer_details> listofcustomer = new ArrayList<>();
        
        try {

            Connection connection=JDBCConnection.forMySQLConnection();

            PreparedStatement preparedStatement = connection.prepareStatement(select_all_customer);  
            ResultSet resultSet = preparedStatement.executeQuery();
            
            while(resultSet.next())
            {
                customer_details customer_details = new customer_details();
                customer_details.setCustomer_Email_id(resultSet.getString("Customer_Email_id"));
                customer_details.setCustomer_Mobile_Number(resultSet.getLong("Customer_Mobile_Number"));
                customer_details.setCustomer_Password(resultSet.getString("Customer_Password"));
                
               listofcustomer.add(customer_details);
            }
            return listofcustomer;
            
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        
        return null;
            }
    
    
    public  static  customer_details selectCustomerDetailsByUsingEmailidOrMobileNumberAndPassword(String emailidormobilenumber,String password)
    {
         
    	try {
			Connection connection=JDBCConnection.forMySQLConnection();
			
			PreparedStatement preparedStatement =connection.prepareStatement(customerLogin);
			
			
			preparedStatement.setString(1, emailidormobilenumber);
			preparedStatement.setString(2, emailidormobilenumber);
			preparedStatement.setString(3, password);
			
			ResultSet resultSet=preparedStatement.executeQuery();
			if(resultSet.next())
			{
				customer_details customer_details = new customer_details();
				customer_details.setCustomerid(resultSet.getInt("Customer_id"));
				customer_details.setCustomer_Email_id(resultSet.getString("Customer_Email_id"));
				customer_details.setCustomer_Mobile_Number(resultSet.getLong("Customer_Mobile_Number"));
				customer_details.setCustomer_Password(resultSet.getString("Customer_Password"));
				customer_details.setCustomer_Name(resultSet.getString("Customer_Name"));
				customer_details.setCustomer_Gender(resultSet.getString("Customer_Gender"));
				return customer_details;
			}
			else
			{
				return null;
			}
			
			
		} 
    	catch (ClassNotFoundException e)
    	{
			e.printStackTrace();
		} 
    	catch (SQLException e)
    	{
			e.printStackTrace();
		}
		return null;
   	 
    }
}


 