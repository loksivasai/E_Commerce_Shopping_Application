package com.shoppping.execption;

public class CustomerDataInvalidException  extends RuntimeException
{
		
		private String Exception;

		public  CustomerDataInvalidException() 
		{
		
		}
		

		public CustomerDataInvalidException(String exception) 
		{
			Exception = exception;
		}

		public String getException() 
		{
			return Exception;
		}

		public void setException(String exception)
		{
			Exception = exception;
		}

		@Override
		public String toString() {
			return "CustomerDetailsInvalidException [Exception=" + Exception + "]";
		}
		
		

	}
	

