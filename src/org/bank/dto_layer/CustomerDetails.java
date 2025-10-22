package org.bank.dto_layer;

import java.sql.Date;
import java.util.List;

import org.bank.service.CustomerService;

public class CustomerDetails {
	private int customerid;
	private String customername;
	private String emailid;
	private long customermobilenumber;
	private long aadharnumber;
	private String pannumber;
	private long accountnumber;
	private int pinnumber;
	private String gender;
	private String address;
	private Date dateofbirth;
	private String ifsccode;
	private double amount;
	private String status;

	public CustomerDetails() {
		// TODO Auto-generated constructor stub
	}

	public CustomerDetails(int customerid, String customername, String emailid, long customermobilenumber,
			long aadharnumber, String pannumber, long accountnumber, int pinnumber, String gender, String address,
			Date dateofbirth, String ifsccode, double amount, String status) {
		super();
		this.customerid = customerid;
		this.customername = customername;
		this.emailid = emailid;
		this.customermobilenumber = customermobilenumber;
		this.aadharnumber = aadharnumber;
		this.pannumber = pannumber;
		this.accountnumber = accountnumber;
		this.pinnumber = pinnumber;
		this.gender = gender;
		this.address = address;
		this.dateofbirth = dateofbirth;
		this.ifsccode = ifsccode;
		this.amount = amount;
		this.status = status;
	}

	public int getCustomerid() {
		return customerid;
	}

	public void setCustomerid(int customerid) {
		this.customerid = customerid;
	}

	public String getCustomername() {
		return customername;
	}

	public void setCustomername(String customername) {
		this.customername = customername;
	}

	public String getEmailid() {
		return emailid;
	}

	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}

	public long getCustomermobilenumber() {
		return customermobilenumber;
	}

	public void setCustomermobilenumber(long customermobilenumber) {
		this.customermobilenumber = customermobilenumber;
	}

	public long getAadharnumber() {
		return aadharnumber;
	}

	public void setAadharnumber(long aadharnumber) {
		this.aadharnumber = aadharnumber;
	}

	public String getPannumber() {
		return pannumber;
	}

	public void setPannumber(String pannumber) {
		this.pannumber = pannumber;
	}

	public long getAccountnumber() {
		return accountnumber;
	}

	public void setAccountnumber(long accountnumber) {
		this.accountnumber = accountnumber;
	}

	public int getPinnumber() {
		return pinnumber;
	}

	public void setPinnumber(int pinnumber) {
		this.pinnumber = pinnumber;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Date getDateofbirth() {
		return dateofbirth;
	}

	public void setDateofbirth(Date dateofbirth) {
		this.dateofbirth = dateofbirth;
	}

	public String getIfsccode() {
		return ifsccode;
	}

	public void setIfsccode(String ifsccode) {
		this.ifsccode = ifsccode;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return " Customer Id :" + customerid + "\n Customer Name :" + customername + "\n Customer Emailid :" + emailid
				+ "\n Customer Mobilenumber :" + customermobilenumber + "\n Customer Aadharnumber :" + aadharnumber
				+ "\n Customer Pannumber :" + pannumber + "\n Customer Accountnumber :" + accountnumber
				+ "\n Customer Pinnumber :" + pinnumber + "\n Customer Gender :" + gender + "\n Customer Address :"
				+ address + "\n Customer Dateofbirth :" + dateofbirth + "\n Customer Ifsccode :" + ifsccode
				+ "\n Customer Amount :" + amount + "\n Customer status :" + status
				+ "\n*****----------*****-----------******";
	}
}
