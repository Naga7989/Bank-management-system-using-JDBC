package org.bank.main;

import java.util.Scanner;

import org.bank.service.AdminService;
import org.bank.service.CustomerService;

public class Main 
{
public static void main(String[] args) {
	CustomerService customerService=new CustomerService();
	AdminService adminService=new AdminService();
	System.out.println("😊***---***Welcome To M16 Bank***---***😊");
	System.out.println("Enter the \n1.For Customer Login \n2.For Customer Registration \n3.For Admin Login");
	Scanner sc=new Scanner(System.in);
	switch (sc.nextInt()) {
	case 1:
		System.out.println("Customer Login");
		customerService.checkforlogin();
		break;
	case 2:
		System.out.println("Customer Registration");
		customerService.customerRegistration();
		break;
	case 3:
		System.out.println("Admin Login");
		adminService.adminlogin();
		break;
	default:
		System.out.println("Invalid Request");
		break;
	}
}
}
