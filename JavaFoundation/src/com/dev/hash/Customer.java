package com.dev.hash;

public class Customer {
	private int custId;
	private String CustName;
	
	public Customer(int custId, String custName) {
		super();
		this.custId = custId;
		this.CustName = custName;
	}
	public int getCustId() {
		return custId;
	}
	public void setCustId(int custId) {
		this.custId = custId;
	}
	public String getCustName() {
		return CustName;
	}
	public void setCustName(String custName) {
		CustName = custName;
	}
	
	
	

}
