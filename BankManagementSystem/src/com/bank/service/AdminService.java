package com.bank.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import com.bank.DAO.AdminDAO;
import com.bank.DAO.CustomerDAO;
import com.bank.DTO.CustomerDetails;

public class AdminService {
	Random r=new Random();
	
	AdminDAO adminDAO=new AdminDAO();
	CustomerDAO customerDAO=new CustomerDAO();
	CustomerDetails customerdetails=new CustomerDetails();
	Scanner sc=new Scanner(System.in);
	public void adminLogin() {
		System.out.println("Enter the Admin Email id");
		String emailid=sc.next();
		System.out.println("Enter the Admin Password");
		String password=sc.next();
		if(adminDAO.selectAdminDetailsByUsingEmailidAndPassword(emailid, password)) {
			System.out.println("Enter \n 1.To Get All Customer Details \n 2.To Get All Account Details \n 3.To Get All Account Closing Request");
			switch (sc.nextInt()) {
			case 1:
				System.out.println("All Customer Details");
				String status="Accepted";
				System.out.println(customerDAO.getAllCustomerByUsingStatus(status));
				break;
			case 2:
				System.out.println("To Get All Account Details");
				List<CustomerDetails> allCustomerByUsingStatus= customerDAO.getAllCustomerByUsingStatus("pending");
				if(allCustomerByUsingStatus==null) {
					System.out.println("No Pending customer found");
					break;
				}
				allCustomerByUsingStatus.stream().forEach(customer->{
					System.out.println("Customer Name :" +customer.getName());
					System.out.println("Customer Email id :"+customer.getEmailid());
					long mobilenumber=customer.getMobilenumber();
					String mb=""+mobilenumber;
					long aadharnumber=customer.getAadharnumber();
					String aa=""+aadharnumber;
					System.out.println("Testing");
					System.out.println("Customer Mobile NUmber "+mb.substring(0,3)+"******"+mb.substring(7,10));
					System.out.println("Customer Aadhar NUmber "+aa.substring(0,3)+"*******"+aa.substring(9,12));
					System.out.println("-----------------------------------------------------------------");
					
				});
				System.out.println("Enter  1.To generate Account Number For Customer  ");
				int number=sc.nextInt();
				switch (number) {
				
				case 1:
					List<CustomerDetails>accepteddeatils=new ArrayList<CustomerDetails>();
					for(int i=0;i<allCustomerByUsingStatus.size();i++) {
						CustomerDetails customerdetails=allCustomerByUsingStatus.get(i);
						Random r=new Random();
						int accountno=r.nextInt(1000000);
						if(accountno<1000000) {
							accountno+=1000000;
						}
						customerdetails.setAccountnumber(accountno);
						int pin=r.nextInt(1000);
						if(pin<1000) {
							pin+=1000;
						}
						customerdetails.setPin(pin);
						accepteddeatils.add(customerdetails);
					}
					customerDAO.updateAccountAndpinByUsingId(allCustomerByUsingStatus);
					System.out.println(accepteddeatils);
					break;
				default:
					System.out.println("Invalid Request");
					break;
				}
				
				break;	

			case 3:
				System.out.println("To Get ALl Closing  Details");
				adminDAO.getAllCustomerClosing();
				String closestatus="Closing";
				if(adminDAO.toCloseTheAccounts(closestatus)) {
					System.out.println("Account Closed Succefully...");
				}
				else {
					System.out.println("NO Account Found...");
				}
				break;	
			default:
				break;
			}
		}
		else {
			System.out.println("Invalid Email and Password");
		}
	}
	public long generateAccountNo() {
		
		int accountno=r.nextInt(1000000);
		return accountno;
	}
	public int generateAccountPinn() {
		int accountpin=r.nextInt(999)+1000;
		return accountpin;

	}

}
