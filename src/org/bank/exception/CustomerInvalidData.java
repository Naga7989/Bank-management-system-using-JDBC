package org.bank.exception;

public class CustomerInvalidData extends RuntimeException {
	
	private String exceptionmsg;

	public CustomerInvalidData() {
	}

	public CustomerInvalidData(String exceptionmsg) {
		this.exceptionmsg = exceptionmsg;
	}

	public String getExceptionmsg() {
		return exceptionmsg;
	}

	public void setExceptionmsg(String exceptionmsg) {
		this.exceptionmsg = exceptionmsg;
	}

	@Override
	public String toString() {
		return "CustomerInvalidData [exceptionmsg=" + exceptionmsg + "]";
	}
	
}
