package org.bank.service;

import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.stream.Collectors;
import org.bank.dao_layer.AdminDAO;
import org.bank.dto_layer.CustomerDetails;

public class AdminService {
	Scanner sc = new Scanner(System.in);
	AdminDAO adminDAO=new AdminDAO();
	CustomerService customerService=new CustomerService();
	public void adminlogin() 
	{
		System.out.println("Enter the Email id");
		String aemailid = sc.next();
		System.out.println("Enter the password");
		String apassword = sc.next();
		if(adminDAO.selectAdminDetailsByUsingEmailidAndPassword(aemailid, apassword))
		{
			System.out.println("Login Successfull");
			System.out.println("Choose \n 1.To Get All Customer Details "
					+ "\n 2.To Accept Pending details "
					+ "\n 3.To Get All Account Closing Requests");
			switch (sc.nextInt()) {
			case 1:
				System.out.println("All Customer Details");
				for(CustomerDetails cd :customerService.allcustomerDetails())
				{
					System.out.println(cd);
				}
				break;
			case 2:
				System.out.println("Accept Pending details");
				acceptPendingDetails();
				
				break;
			case 3:
				System.out.println("All Account Closing Requests");
				break;

			default:
				System.out.println("Invalid Request");
				break;
			}
		}
		else {
			System.out.println("Invalid EmailId And Password");
		}
	}
	public List<CustomerDetails> pendingStatusDisplay()
	{//AdminService
		List<CustomerDetails> customerdetails=customerService.getAllPendingDetails();
		for(CustomerDetails cd :customerdetails)
		{
		System.out.println("Customer Name :"+cd.getCustomername());
		System.out.println("Customer Emailid :"+cd.getEmailid());
		String mobile=""+cd.getCustomermobilenumber();
        System.out.println("Customer Mobilenumber :"+mobile.substring(0, 3)+"****"+mobile.substring(6,9));
        System.out.println("Customer Gender :"+cd.getGender());
        System.out.println("Customer Address :"+cd.getAddress());
        System.out.println("Customer Amount :"+cd.getAmount());
        System.out.println("*****----------*****-----------******");
		}
		System.out.println("Enter Emailid of the Customer");
		String cemailid=sc.next();
		 return customerdetails.stream().filter((customer)->customer.getEmailid(
				).equals(cemailid)).collect(Collectors.toList());
	}
	public void acceptPendingDetails( ) {
		
		CustomerDetails customerDetails =pendingStatusDisplay().get(0);
		
		Random random=new Random();
		int accountnumber=random.nextInt(10000000);
		if(accountnumber<1000000)
		{
			accountnumber+=1000000;
		}
		int pin=random.nextInt(10000);
		if(pin<1000)
		{
			pin+=1000;
		}
		customerDetails.setAccountnumber(accountnumber);
		customerDetails.setPinnumber(pin);
		customerDetails.setIfsccode("M16BANK007");
		customerDetails.setStatus("ACTIVE");
		
		if(customerService.updateingValuesOfAccountNumberAndPin(customerDetails))
		{
			System.out.println(customerDetails.getCustomername()+" Details Updated Sucessfully");
			System.out.println("Account Number :"+customerDetails.getAccountnumber());
			System.out.println("Pin Number :"+customerDetails.getPinnumber());
		}
		//return customerDetails;
	}
}
