package com.shopping.dto;

import java.time.LocalDate;

public class payment_details 
{
	public int Payment_id;
	public int Customer_id;
	public int Product_id;
	public String Payment_Type;
	public String Payment_Status;
	public double Payment_Amount;
	public LocalDate Payment_Date;
	
	public payment_details()
	{
		
	}

	public payment_details(int payment_id, int customer_id, int product_id, String payment_Type, String payment_Status,
			double payment_Amount, LocalDate payment_Date) 
	{
	
		Payment_id = payment_id;
		Customer_id = customer_id;
		Product_id = product_id;
		Payment_Type = payment_Type;
		Payment_Status = payment_Status;
		Payment_Amount = payment_Amount;
		Payment_Date = payment_Date;
	}

	public int getPayment_id() {
		return Payment_id;
	}

	public void setPayment_id(int payment_id) {
		Payment_id = payment_id;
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

	public String getPayment_Type() {
		return Payment_Type;
	}

	public void setPayment_Type(String payment_Type) {
		Payment_Type = payment_Type;
	}

	public String getPayment_Status() {
		return Payment_Status;
	}

	public void setPayment_Status(String payment_Status) {
		Payment_Status = payment_Status;
	}

	public double getPayment_Amount() {
		return Payment_Amount;
	}

	public void setPayment_Amount(double payment_Amount) {
		Payment_Amount = payment_Amount;
	}

	public LocalDate getPayment_Date() {
		return Payment_Date;
	}

	public void setPayment_Date(LocalDate payment_Date) {
		Payment_Date = payment_Date;
	}
	
    @Override
    public String toString() {
        // Close match to the format in your screenshot
        return "PaymentDetails [paymentid=" + Payment_id+
                ", customerid=" + Customer_id +
                ", productid=" + Product_id+
                ", paymenttype=" + Payment_Type +
                ", paymentstatus=" + Payment_Status + "]";
    }

}
