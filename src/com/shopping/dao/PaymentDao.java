package com.shopping.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;


import com.shopping.dto.payment_details;
import com.shopping.util.JDBCConnection;

public class PaymentDao {

    private static final String insert = 
        "INSERT INTO payment_details (Customer_Id, Product_Id, Payment_Id, Payment_Amount, Payment_Type, Payment_Status, Payment_Date) " +
        "VALUES (?, ?, ?, ?, ?, ?, ?)";

    public boolean insertProductDetails(payment_details paymentDetails) {
        try {
            Connection connection = JDBCConnection.forMySQLConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(insert);

            preparedStatement.setInt(1, paymentDetails.getCustomer_id());
            preparedStatement.setInt(2, paymentDetails.getProduct_id());
            preparedStatement.setInt(3, paymentDetails.getPayment_id());
            preparedStatement.setDouble(4, paymentDetails.getPayment_Amount());
            preparedStatement.setString(5, paymentDetails.getPayment_Type());
            preparedStatement.setString(6, paymentDetails.getPayment_Status());
            preparedStatement.setDate(7, Date.valueOf(paymentDetails.getPayment_Date()));

            int result = preparedStatement.executeUpdate();
            if (result != 0) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
