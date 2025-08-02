package com.bank.exception;

public class CustomerDataInvalidException extends RuntimeException {

	private String exceptionmsg;

	public CustomerDataInvalidException() {
		
	}

	public CustomerDataInvalidException(String exceptionmsg) {
		
		this.exceptionmsg = exceptionmsg;
	}

	public String getExceptionmsg() {
		return exceptionmsg;
	}

	public void setExceptionmsg(String exceptionmsg) {
		
		this.exceptionmsg = exceptionmsg;
	}
	
	
}
