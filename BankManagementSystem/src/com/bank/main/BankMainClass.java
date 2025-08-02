package com.bank.main;

import java.util.Scanner;

import com.bank.service.AdminService;
import com.bank.service.CustomerService;

public class BankMainClass {

	public static void main(String[] args) {
		CustomerService customerservice=new CustomerService();
		AdminService adminservice=new AdminService();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Entert \n 1.customer Registration \n 2.Customer Login  \n 3.Admin Login");
		
		switch (sc.nextInt()) {
		case 1:
			System.out.println("Customer Registration");
			customerservice.CustomerRegistration();
			break;
		case 2:
			System.out.println("Customer Login");
			customerservice.customerLogin();
			break;
		case 3:
			System.out.println("Admin Login");
			adminservice.adminLogin();
			break;	

		default:
			System.out.println("Invalid Request");
			
			break;
		}
	}
}
