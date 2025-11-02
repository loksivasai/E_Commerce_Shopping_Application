package com.shopping.dto;

public class customer_details
{
    private int customerid;
	private String Customer_Name;
	private String Customer_Email_id;
	private long Customer_Mobile_Number;
	private String Customer_Address;
	private String Customer_Gender;
	private String Customer_Password;
	
     



	public customer_details() {
		super();
	}

	public customer_details(int customerid, String customer_Name, String customer_Email_id, long customer_Mobile_Number,
			String customer_Address, String customer_Gender, String customer_Password) {

		this.customerid = customerid;
		Customer_Name = customer_Name;
		Customer_Email_id = customer_Email_id;
		Customer_Mobile_Number = customer_Mobile_Number;
		Customer_Address = customer_Address;
		Customer_Gender = customer_Gender;
		Customer_Password = customer_Password;
	}

	
	public int getCustomerid() {
		return customerid;
	}

	public void setCustomerid(int customerid) {
		this.customerid = customerid;
	}

	public String getCustomer_Name() {
		return Customer_Name;
	}

	public void setCustomer_Name(String customer_Name) {
		Customer_Name = customer_Name;
	}

	public String getCustomer_Email_id() {
		return Customer_Email_id;
	}

	public void setCustomer_Email_id(String customer_Email_id) {
		Customer_Email_id = customer_Email_id;
	}

	public long getCustomer_Mobile_Number() {
		return Customer_Mobile_Number;
	}

	public void setCustomer_Mobile_Number(long customer_Mobile_Number) {
		Customer_Mobile_Number = customer_Mobile_Number;
	}

	public String getCustomer_Address() {
		return Customer_Address;
	}

	public void setCustomer_Address(String customer_Address) {
		Customer_Address = customer_Address;
	}

	public String getCustomer_Gender() {
		return Customer_Gender;
	}

	public void setCustomer_Gender(String customer_Gender) {
		Customer_Gender = customer_Gender;
	}

	public String getCustomer_Password() {
		return Customer_Password;
	}

	public void setCustomer_Password(String customer_Password) {
		Customer_Password = customer_Password;
	}

//	
//	@Override
//	public String toString() {
//		return "customer_details [customerid=" + customerid + ", Customer_Name=" + Customer_Name
//				+ ", Customer_Email_id=" + Customer_Email_id + ", Customer_Mobile_Number=" + Customer_Mobile_Number
//				+ ", Customer_Address=" + Customer_Address + ", Customer_Gender=" + Customer_Gender
//				+ ", Customer_Password=" + Customer_Password + "]";
//	}

	
	 @Override
	    public String toString() {
	        return "CustomerDetails [id=" + customerid + ", name=" + Customer_Name + ", email=" + Customer_Email_id +"]";
	        
	 }


}
