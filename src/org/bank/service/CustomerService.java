package org.bank.service;

import java.sql.Date;
//import java.sql.ResultSet;
//import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

import org.bank.dao_layer.CustomerDAO;
import org.bank.dto_layer.CustomerDetails;
import org.bank.dto_layer.TransactionDetails;
import org.bank.exception.CustomerInvalidData;

public class CustomerService {

	Scanner sc = new Scanner(System.in);
	CustomerDAO customerDAO = new CustomerDAO();
	TransactionService transactionService = new TransactionService();

//	String emailOrMobileNo;
	public void customerRegistration() {
		List<CustomerDetails> allcustomerdetails = customerDAO.getAllCustomerDetails();
		CustomerDetails customerDetails = new CustomerDetails();
		System.out.println("Enter Customer Name");
		String cname = sc.next();
		if (cname.matches("[a-zA-Z]+")) {
			customerDetails.setCustomername(cname);
		} else {
			throw new CustomerInvalidData("Invalid Customer Name");
		}
		System.out.println("Enter The Customer Email");

		while (true) {
			try {
				String cemail = sc.next().toLowerCase();
				if (cemail.endsWith("@gmail.com") && cemail.charAt(0) >= 'a' && cemail.charAt(0) <= 'z') {
					long emailcount = allcustomerdetails.stream()
							.filter((customer) -> customer.getEmailid().equals(cemail)).count();
					if (emailcount > 0) {
						throw new CustomerInvalidData("Already EmailId Existed");
					} else {
						customerDetails.setEmailid(cemail);
						break;
					}
				} else {
					throw new CustomerInvalidData("Invalid EmailId Name");
				}
			} catch (CustomerInvalidData e) {
				System.out.println(e.getExceptionmsg());
				System.out.println("Re-Enter the Valid-EmailId");
			}
		}

		System.out.println("Enter Customer Mobile Number");
		while (true) {
			try {
				long cmobilenumber = sc.nextLong();
				if (cmobilenumber >= 6000000000l && cmobilenumber <= 9999999999l) {

					long mobilecount = allcustomerdetails.stream()
							.filter((customer) -> customer.getCustomermobilenumber() == cmobilenumber).count();
					if (mobilecount > 0) {
						throw new CustomerInvalidData("Already MobileNumber existed");
					}

					else {
						customerDetails.setCustomermobilenumber(cmobilenumber);
						break;
					}
				} else {
					throw new CustomerInvalidData("Invalid Mobile Number");
				}
			} catch (CustomerInvalidData e) {
				System.out.println(e.getExceptionmsg());
				System.out.println("Re-Enter the Valid-Mobile Number");
			}
		}
		System.out.println("Enter Customer Aadhar Number");
		while (true) {
			try {
				long caadharnumber = sc.nextLong();
				if (caadharnumber >= 100000000000l && caadharnumber <= 999999999999l) {
					long caadharcount = allcustomerdetails.stream()
							.filter((customer) -> customer.getAadharnumber() == caadharnumber).count();
					if (caadharcount > 0) {
						throw new CustomerInvalidData("Already AadharNumber Existed");
					} else {
						customerDetails.setAadharnumber(caadharnumber);
						break;
					}
				} else {
					throw new CustomerInvalidData("Invalid Aadhar Number");
				}
			} catch (CustomerInvalidData e) {
				System.out.println(e.getExceptionmsg());
				System.out.println("Re-Enter the Aadhar Number");
			}
		}

		System.out.println("Enter Customer PAN Number");
		String cpannumber = sc.next();
		if (cpannumber.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}")) {
			long cpancount = allcustomerdetails.stream()
					.filter((customer) -> customer.getPannumber().equals(cpannumber)).count();
			if (cpancount > 0) {
				throw new CustomerInvalidData("Already PAN Number Existed");
			} else {
				customerDetails.setPannumber(cpannumber);
			}
		} else {
			throw new CustomerInvalidData("Invalid PAN Number");
		}
		System.out.println("Enter Customer Gender");
		String cgender = sc.next();
		if (cgender.equalsIgnoreCase("Male") || cgender.equalsIgnoreCase("Female")
				|| cgender.equalsIgnoreCase("Others")) {
			customerDetails.setGender(cgender);
		} else {
			throw new CustomerInvalidData("Invalid Gender");
		}
		System.out.println("Enter Customer Date Of Birth");
		String dob = sc.next();
		System.out.println("Enter Customer Address");
		String caddress = sc.next();
		System.out.println("Enter Amount");
		double amount = sc.nextDouble();
		if (amount > 0) {
			customerDetails.setAmount(amount);
		} else {
			throw new CustomerInvalidData("Invalid Amount");
		}
		customerDetails.setDateofbirth(Date.valueOf(dob));
		customerDetails.setAddress(caddress);
		if (customerDAO.insertCustomerDetails(customerDetails)) {
			System.out.println("Registration Successfull");
		} else {
			System.out.println("Server Error");
		}
	}

	public List<CustomerDetails> getAllPendingDetails() {
		return customerDAO.selectCustomerDetailsByUsingStatus();
	}

	public List<CustomerDetails> allcustomerDetails() {
		return customerDAO.getAllCustomerDetails();
	}

	public boolean updateingValuesOfAccountNumberAndPin(CustomerDetails customerDetails) {
		return customerDAO.setValuesByUsingEmailid(customerDetails);

	}
	/*
	 * public CustomerDetails updateValues() { AdminService adminService=new
	 * AdminService(); return adminService.acceptPendingDetails(); }
	 */

	public void checkforlogin() {
		System.out.println("Enter Emailid Or Mobile Number");
		String emailOrMobileNo = sc.next();
//		this.emailOrMobileNo=emailOrMobileNo;
		CustomerDetails customerDetails = customerDAO.selectByUsingEmailidorMobileNumber(emailOrMobileNo);

		if (customerDetails != null) {
			if (customerDetails.getStatus().equals("ACTIVE")) {
				System.out.println("Enter the Pin");
				if (customerDetails.getPinnumber() == sc.nextInt()) {
					System.out.println("Account Login Sucessfully");
					customerOperations(emailOrMobileNo);
				} else {
					System.out.println("Invalid pin number");
				}
			} else
				System.out.println("Account is Still Pending...");
		} else {
			System.out.println("Invalid Credentials...");
		}
	}

	public void customerOperations(String emailOrMobileNo) {
		boolean tocontinue = true;
		while (tocontinue) {
			System.out.println(" Choose the Option \n 1. For Debit \n 2. For Credit \n 3. For Check Balance \n 4. "
					+ "For Check Statement \n 5. For Mobile Transaction \n 6. For Change PIN \n 7. For Closing Account");
			switch (sc.nextInt()) {
			case 1:
				System.out.println("Debit");
				debitOperation(emailOrMobileNo);
				break;
			case 2:
				System.out.println("Credit");
				creditOperation(emailOrMobileNo);
				break;
			case 3:
				System.out.println("Check Balance");
				checkAmount(emailOrMobileNo);
				break;
			case 4:
				System.out.println("Check Statement");
				checkStatement(emailOrMobileNo);
				break;
			case 5:
				System.out.println("Mobile Transaction");
				break;
			case 6:
				System.out.println("Change PIN");
				changePin(emailOrMobileNo);
				break;
			case 7:
				System.out.println("Closing Account ");
				break;

			default:
				System.out.println("Invalid Request");
				break;
			}
			int nextChoice;
			while (true) {
				System.out.println("\nDo you want to continue?");
				System.out.println("1. Continue\n2. Exit");

				nextChoice = sc.nextInt();
				if (nextChoice == 1 || nextChoice == 2) {
					break;
				} else {
					System.out.println("Invalid choice! Please enter 1 or 2.");
				}
			}

			if (nextChoice == 2) {
				tocontinue = false; // Exit from outer loop
			}
		}
		System.out.println("Thank you for using our Banking Service!");
	}

	public void debitOperation(String emailOrMobileNo) {
		// Two-Factor Authentication
		System.out.println("Enter the Account Number");
		int accountnumber = sc.nextInt();
		CustomerDetails customerDetails = customerDAO.selectCustomerDetailsByUsingAccountNumber(accountnumber,
				emailOrMobileNo);
		if (customerDetails != null) {
			System.out.println("Enter Amount");
			double uamount = sc.nextDouble();
			double databaseammount = customerDetails.getAmount();
			if (uamount <= databaseammount) {
				double balanceamount = databaseammount - uamount;
				if (customerDAO.updateCustomerAmount(balanceamount, accountnumber)) {
					System.out.println(balanceamount);
					System.out.println("Amount Debited Sucessfully");
					TransactionDetails transactionDetails = new TransactionDetails();
					transactionDetails.setTransactiontype("DEBIT");
					transactionDetails.setTransactionamount(uamount);
					transactionDetails.setTransactiondate(LocalDate.now());
					transactionDetails.setTransactiontime(LocalTime.now());
					transactionDetails.setAccountnumber(accountnumber);
					transactionDetails.setBalanceamount(balanceamount);
					transactionDetails.setRaccountnumber(accountnumber);
					transactionService.addTransactionDetails(transactionDetails);
				} else {
					System.out.println("Under process...");
				}
			} else {
				System.out.println("Insufficent Amount");
			}
		} else {
			System.out.println("Invalid Account number");
		}
	}

	public void creditOperation(String emailOrMobileNo) {
		// Two-Factor Authentication
		System.out.println("Enter the Account Number");
		int accountnumber = sc.nextInt();
		CustomerDetails customerDetails = customerDAO.selectCustomerDetailsByUsingAccountNumber(accountnumber,
				emailOrMobileNo);
		if (customerDetails != null) {
			System.out.println("Enter Amount for Credit");
			double creditamount = sc.nextDouble();
			double databaseammount = customerDetails.getAmount();
			if (creditamount > 0) {
				double balanceamount = databaseammount + creditamount;
				if (customerDAO.updateCustomerAmount(balanceamount, accountnumber)) {
					System.out.println(balanceamount);
					System.out.println("Amount Credited Sucessfully");
					TransactionDetails transactionDetails = new TransactionDetails();
					transactionDetails.setTransactiontype("CREDIT");
					transactionDetails.setTransactionamount(creditamount);
					transactionDetails.setTransactiondate(LocalDate.now());
					transactionDetails.setTransactiontime(LocalTime.now());
					transactionDetails.setAccountnumber(accountnumber);
					transactionDetails.setBalanceamount(balanceamount);
					transactionDetails.setRaccountnumber(accountnumber);
					transactionService.addTransactionDetails(transactionDetails);
				} else {
					System.out.println("Under process...");
				}
			} else {
				System.out.println("Invalid Amount request...");
			}
		} else {
			System.out.println("Invalid Account number");
		}
	}

	public void checkAmount(String emailOrmobile) {
		CustomerDetails customerDetails = customerDAO.selectByUsingEmailidorMobileNumber(emailOrmobile);
		System.out.println("BALANCE AMOUNT :" + customerDetails.getAmount());
	}

	public void checkStatement(String emailOrmobile) {
		CustomerDetails customerDetails = customerDAO.selectByUsingEmailidorMobileNumber(emailOrmobile);
		if (customerDetails != null) {
			long accountnumber = customerDetails.getAccountnumber();
			if (accountnumber != 0) {
				List<TransactionDetails> details = transactionService.gettingDetails((int) accountnumber);
				if (details != null) {
					details.stream().forEach(t -> System.out.println(t));
				} else {
					System.out.println("No Transactions Found");
				}
			} else {
				System.out.println("Account Status is Still Pending");
			}
		}
	}
	
	private void changePin(String emailOrphoneNo) 
	{
		System.out.println("Enter New Pin");
		int newpin=sc.nextInt();
		System.out.println("Confirm Pin");
		int confirmPin=sc.nextInt();
		if(newpin==confirmPin)
		{
			CustomerDetails details = customerDAO.selectByUsingEmailidorMobileNumber(emailOrphoneNo);
			
			if(customerDAO.updatePinNumberByUsingEmailidOrMobileNo(confirmPin, details.getAccountnumber()))
			{
				System.out.println("Pin Updated Sucessfully");
			}
			else {
				System.out.println("Server error 500");
			}
		}
		else {
			System.out.println("Enter Valid Confiorm Pin");
		}	
	}
}
