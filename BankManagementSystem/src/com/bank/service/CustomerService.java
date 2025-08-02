package com.bank.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import com.bank.DAO.CustomerDAO;
import com.bank.DAO.TransactionDetailsDAO;
import com.bank.DTO.CustomerDetails;
import com.bank.DTO.TransactionDetails;
import com.bank.exception.CustomerDataInvalidException;

public class CustomerService {
	Random r = new Random();
	Scanner sc = new Scanner(System.in);
	CustomerDAO customerDAO = new CustomerDAO();
	CustomerDetails customerdetails = new CustomerDetails();
	TransactionDetailsDAO transactionDAO=new TransactionDetailsDAO();

	public void CustomerRegistration() {

		CustomerDAO customerDAO = new CustomerDAO();
		

		System.out.println("Enter the customer name");
		String name = sc.next();
		for (int i = 0; i <= name.length() - 1; i++) {
			char ch = name.charAt(i);
			if (Character.isDigit(ch)) {
				throw new CustomerDataInvalidException("Invalid Name");
			} else {
				customerdetails.setName(name);

			}

		}

		while (true) {
			System.out.println("Enter the customer emailid");
			try {
				String emailid = sc.next();
				if (emailid.endsWith("@gmail.com") && Character.isAlphabetic(emailid.charAt(0))) {
						customerdetails.setEmailid(emailid);
					
					break;

				} else {
					throw new CustomerDataInvalidException("Invalid Email ID");

				}
			} catch (CustomerDataInvalidException e) {
				System.err.println(e.getExceptionmsg());
				System.out.println("Re-enter Email id");

			}

		}

		while (true) {
			System.out.println("Enter the customer mobile number");
			long mobilenumber = sc.nextLong();
			if (mobilenumber >= 6000000000l && mobilenumber <= 9999999999l) {
				customerdetails.setMobilenumber(mobilenumber);
				break;
			} else {
				System.err.println("Invalid Mobile Number");

			}
		}

		while (true) {
			System.out.println("Enter the customer aadhar number");
			long aadharnumber = sc.nextLong();
			if (aadharnumber >= 100000000000l && aadharnumber <= 999999999999l) {
				customerdetails.setAadharnumber(aadharnumber);
				break;
			} else {
				System.err.println("Invalid Aadhar Number");
			}
		}

		System.out.println("Enter the customer address");
		String address = sc.next();
		System.out.println("Enter the customer gender");
		String gender = sc.next();
		System.out.println("Enter the  customer amount");
		double amount = sc.nextDouble();
		if (amount > 0) {
			customerdetails.setAmount(amount);
		} else {
			throw new CustomerDataInvalidException("Invalid Amount ");
		}
		System.out.println("Enter the Status Account");
		String status = sc.next();
		if (status != null) {
			customerdetails.setStatus(status);
		}

		customerdetails.setAddress(address);

		customerdetails.setGender(gender);

		if (customerDAO.insertCustomerDetails(customerdetails)) {
			System.out.println("Data Inserted");
		} else {
			System.out.println("server Error");
		}
	}
	
	
	public void customerLogin() {
		System.out.println("Enter the Customer Emailid or AccountNumber");
		String emailidoraccountnumber = sc.next();
		System.out.println("Enter the Customer Pin");
		int pin = sc.nextInt();
		CustomerDetails  customerDetails = customerDAO
				.selectCustomerDetailsByUsingEmailidOrAccountNOAndPin(emailidoraccountnumber, pin);
		if (customerdetails != null) {

			String[] capchadata = { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q",
					"R", "S", "T", "U", "V", "W", "X", "Y", "Z", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k",
					"l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "1", "2", "3", "4", "5",
					"6", "7", "8", "9" };
			String captch = "";
			for (int i = 0; i < 4; i++) {
				int capchapik = r.nextInt(capchadata.length);
				captch = captch + capchadata[capchapik];

			}
			System.out.println("CAPTCHA : " + captch);
			System.out.println("ENTER THE CAPTCHA");
			boolean captchastatus=true;
			while(captchastatus) {
				try {
					
					String usercaptcha = sc.next();
					if (usercaptcha.equals(captch)) {
						if (customerDetails.getGender().equalsIgnoreCase("male")) {
							System.out.println("Hello \n MR." + customerDetails.getName());
							captchastatus=false;
							if(customerDetails.getStatus().equalsIgnoreCase("Accepted")) {
								customerOperations(customerDetails);
								
							}else {
								System.out.println("Request Pending");
							}
					}
						if (customerDetails.getGender().equalsIgnoreCase("female")) {
							System.out.println("Hello \n MISS." + customerDetails.getName());
							captchastatus=false;
							if(customerDetails.getStatus().equalsIgnoreCase("Accepted")) {
								customerOperations(customerDetails);
							}else {
								System.out.println("Request Pending");
							}
						}
							
					
					} else {
						throw new CustomerDataInvalidException("Invalid Captcha");
					}	
				}catch (CustomerDataInvalidException e) {
						
					System.out.println(e.getExceptionmsg());
					System.out.println("RE-Enter Valid Captcha...");
				}
			}
			} else {
				System.out.println("Invalid Captcha");
			}

		}
	public void customerOperations(CustomerDetails customerDetails) {
		
		System.out.println("ENter \n 1. For Credit \n 2. For Debit \n 3.For Check Statment \n 4.For Check Balance"
				+ "\n 5.Update PIN \n 6.Close Account");
		switch (sc.nextInt()) {
		case 1:
			System.out.println("Credit");
			credit(customerDetails);
			break;
		case 2:
			
			System.out.println("Dedit");
			debit(customerDetails);
			
			break;
		case 3:
			System.out.println("Check statment");
			checkStatement(customerDetails);
			break;
		case 4:
			System.out.println("Check Balance");
			checkBalance();
			break;
		case 5:
			System.out.println("Update PIN");
			updatePIN(customerDetails);
			break;
		case 6:
			System.out.println("Close Account");
			toCloseAccount(customerDetails);
			break;

		default:
			break;
		}
	}
	
	public void debit(CustomerDetails customerDetails) {
		System.out.println("Enter the Account Number");
		long accountno=sc.nextLong();
		System.out.println("Enter the PIN");
		int pin=sc.nextInt();
		if(customerDetails.getAccountnumber()==accountno) {
			if(customerDAO.selectCustomerDetailsByUsingAccountnoAndPin(accountno, pin)) {
				System.out.println("Enter the Amount To debit");
				double amount=sc.nextDouble();
				if(amount>0 && amount<customerDetails.getAmount()) {
					double debit=customerDetails.getAmount()-amount;
					if(customerDAO.toDebitUpdateMethod(debit, accountno)) {
						TransactionDetails transactiondetails=new TransactionDetails();
						transactiondetails.setTransactiontype("Debit");
						transactiondetails.setTransactionamount(amount);
						transactiondetails.setTransactiondate(LocalDate.now());
						transactiondetails.setTransactiontime(LocalTime.now());
						transactiondetails.setBalanceamount(debit);
						transactiondetails.setAccountnumber(accountno);
						transactiondetails.setTransactionstatus("Successfull");
						transactionDAO.insertTransactionDetails(transactiondetails);
						System.out.println("Debited Successfully...");
					}
					else {
						System.out.println("Debit Not Done");
					}
				}
				else {
					System.out.println("Invalid AMount.....");
				}
			}
		}else {
			System.out.println("Invalid User Account");
		}
	}
	public void checkBalance() {
		
		System.out.println("Enter the PIN");
		int pin=sc.nextInt();
		double amount=customerDAO.toCheckBalanceByUsingAccountnoAndPIN(pin);
		System.out.println("Current Balance is "+amount);
		
	}
	public void credit(CustomerDetails customerDetails) {
		System.out.println("Enter the Account No");
		long accountno=sc.nextLong();
		System.out.println("Enter the PIN");
		int pin=sc.nextInt();
		if(customerDetails.getAccountnumber()==accountno) {
			if(customerDAO.selectCustomerDetailsByUsingAccountnoAndPin(accountno, pin)) {
				System.out.println("Enter the Amount");
				double creditamount=sc.nextDouble();
				if(creditamount>0) {
					double amount=customerDetails.getAmount()+creditamount;
					
					if(customerDAO.toDebitUpdateMethod(amount, accountno)) {
						TransactionDetails transactiondetails=new TransactionDetails();
						transactiondetails.setTransactiontype("Credit");
						transactiondetails.setTransactionamount(creditamount);
						transactiondetails.setTransactiondate(LocalDate.now());
						transactiondetails.setTransactiontime(LocalTime.now());
						transactiondetails.setBalanceamount(amount);
						transactiondetails.setAccountnumber(accountno);
						transactiondetails.setTransactionstatus("Successfull");
						transactionDAO.insertTransactionDetails(transactiondetails);
						System.out.println("Credited Successfully...");
					}
					else {
						System.out.println("Credit Not Done");
					}
				}
			}
			
		}
		
	}
	public void checkStatement(CustomerDetails customerDetails) {
		
		System.out.println("Enter the Account Number");
		long accountno=sc.nextLong();
		if(customerDetails.getAccountnumber()==accountno) {
			List<TransactionDetails> td=transactionDAO.toCheckStatement(accountno);
			for(TransactionDetails tl:td) {
				System.out.println(tl.getAccountnumber());
				System.out.println(tl.getBalanceamount());
				System.out.println(tl.getTransactionamount());
				System.out.println(tl.getTransactionstatus());
				System.out.println(tl.getTransactiontype());
				System.out.println(tl.getTransactiondate());
				System.out.println(tl.getTransactiontime());
				System.out.println("---------------------------------------");
			}
		}	
		
	}
	public void updatePIN(CustomerDetails customerDetails) {
		
		System.out.println("Enter the Account No");
		long accountno=sc.nextLong();
		System.out.println("Enter the Updated PIN");
		int oldpin=sc.nextInt();
		if(customerDetails.getAccountnumber()==accountno) {
			if(customerDAO.selectCustomerDetailsByUsingAccountnoAndPin(accountno, oldpin)) {
				System.out.println("Enter the new PIN(Must be 4 Digits )");
				int newpin=sc.nextInt();
				if(String.valueOf(newpin).length()==4) {
					if(customerDAO.toUpdatePIN(accountno, newpin)) {
						System.out.println("PIN updated Successfully....");
					}
					else {
						System.out.println("Failed to Update PIN try Again");
					}
				}
				
			}
			
		}else {
			throw new CustomerDataInvalidException("Invalid User Details");
		}	
	}
	
	
	public void toCloseAccount(CustomerDetails customerDetails) {
		
		System.out.println("Enter the Accountno");
		long accountno=sc.nextLong();
		System.out.println("Enter the PIN");
		int pin=sc.nextInt();
		if(customerDetails.getAccountnumber()==accountno) {
			if(customerDAO.selectCustomerDetailsByUsingAccountnoAndPin(accountno, pin)) {
				String status="Closing";
				boolean flag=true;
				
					if(customerDetails.getAmount()>=0) {
						System.out.println("Your Account Balance is "+customerDetails.getAmount());
						System.out.println("Are you sure to close the Account ");
						System.out.println("Enter 1.To yes \n2.No");
						int num=sc.nextInt();
						switch (num) {
						case 1:
							double balanceamount=0;
							balanceamount=customerDetails.getAmount()+balanceamount;
							balanceamount=customerDetails.getAmount()-balanceamount;
							if(customerDAO.toSetAmountZero(accountno, balanceamount)) {
								System.out.println("Your Account is ready to close....");
							}
							if(customerDAO.toCloseAccount(status, accountno)) {
								System.out.println("Account Closed Successfully....");
								System.out.println("----Thank You----");

							}
							else {
								break;
							}
							break;

						default:
							System.out.println("Request Failed...");
							break;
						}
						
							
					}
					
					
				}
			else {
				System.out.println("Invalid Credentials");
			}
		}
		else {
			throw new CustomerDataInvalidException("Invalid User Account");
		}	
	}
}
