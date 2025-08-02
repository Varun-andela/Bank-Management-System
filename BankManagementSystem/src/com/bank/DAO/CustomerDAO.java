package com.bank.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.xml.crypto.Data;

import com.bank.DTO.CustomerDetails;
import com.bank.util.DatabaseConnection;

public class CustomerDAO {
	/*
	 * customer_account_number, customer_pin, customer_amount, status
	 */

	private final static String selectall = "select * from customer_details";
	private final static String insert = "insert into customer_details(customer_name, customer_emailid, customer_mobile_number, customer_aadhar_number, customer_address, customer_gender,customer_amount,status) values(?,?,?,?,?,?,?,?)";
	private final static String customerlogin = "select * from customer_details where (customer_emailid=? or customer_account_number=?) and customer_pin=?";
	private final static String select_all_customer_details = "select * from customer_details where customer_account_number=?  and customer_pin=?";
	private final static String check_balance = "select customer_amount from customer_details where customer_pin=?";
	private final static String updateDebitAmount = "update customer_details set customer_amount=? where customer_account_number=?";
	
	private final static String to_update_PIN="update customer_details set customer_pin=? where customer_account_number=? ";
	
	private final static String to_Close_Account="update customer_details set status=? where customer_account_number=?";
	
	private final static String to_set_amount_zero="update customer_details set  customer_amount=? where customer_account_number=?";

	public boolean insertCustomerDetails(CustomerDetails customerDetails) {
		try {
			Connection connection = DatabaseConnection.forMySqlconnection();
			PreparedStatement preparestatement = connection.prepareStatement(insert);
			preparestatement.setString(1, customerDetails.getName());
			preparestatement.setString(2, customerDetails.getEmailid());
			preparestatement.setLong(3, customerDetails.getMobilenumber());
			preparestatement.setLong(4, customerDetails.getAadharnumber());
			preparestatement.setString(5, customerDetails.getAddress());
			preparestatement.setString(6, customerDetails.getGender());
			preparestatement.setDouble(7, customerDetails.getAmount());
			preparestatement.setString(8, customerDetails.getStatus());

			int result = preparestatement.executeUpdate();
			if (result != 0) {
				return true;
			} else {
				return false;
			}

		} catch (ClassNotFoundException e) {

			e.printStackTrace();
			return false;
		} catch (SQLException e) {

			e.printStackTrace();
			return false;
		}
	}

	public List<CustomerDetails> getAllCustomerByUsingStatus(String status) {

		List<CustomerDetails> listcustomerdetails = new ArrayList<CustomerDetails>();
		String selectallcustomerdetailsbyusingstatus = "select * from customer_details where status=?";
		try {
			Connection connection = DatabaseConnection.forMySqlconnection();
			PreparedStatement preparestatement = connection.prepareStatement(selectallcustomerdetailsbyusingstatus);
			preparestatement.setString(1, status);
			ResultSet resultset = preparestatement.executeQuery();

			if (resultset.isBeforeFirst()) {
				while (resultset.next()) {
					String name = resultset.getString("customer_name");
					String emaild = resultset.getString("customer_emailid");
					long mobilenumber = resultset.getLong("customer_mobile_number");
					long aadharnumber = resultset.getLong("customer_aadhar_number");

					CustomerDetails customerdetails = new CustomerDetails();
					customerdetails.setName(name);
					customerdetails.setEmailid(emaild);
					customerdetails.setMobilenumber(mobilenumber);
					customerdetails.setAadharnumber(aadharnumber);
					listcustomerdetails.add(customerdetails);
					return listcustomerdetails;

				}
				return listcustomerdetails;
			} else {
				return null;
			}
		} catch (ClassNotFoundException e) {

			e.printStackTrace();
			return null;
		} catch (SQLException e) {

			e.printStackTrace();
			return null;
		}

	}

	public void updateAccountAndpinByUsingId(List<CustomerDetails> list) {
		String update = "update customer_details set customer_account_number=?, customer_pin=?,status=? where customer_emailid=?";
		try {
			Connection connection = DatabaseConnection.forMySqlconnection();
			PreparedStatement preparestatement = connection.prepareStatement(update);
			for (CustomerDetails customerdetails : list) {
				preparestatement.setLong(1, customerdetails.getAccountnumber());
				preparestatement.setLong(2, customerdetails.getPin());
				preparestatement.setString(3, "Accepted");
				preparestatement.setString(4, customerdetails.getEmailid());
				preparestatement.addBatch();
			}
			System.out.println(preparestatement);
			int[] batch = preparestatement.executeBatch();
			System.out.println("Updated");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {

			e.printStackTrace();
		}
	}

	public CustomerDetails selectCustomerDetailsByUsingEmailidOrAccountNOAndPin(String emailid, int pin) {
		try {
			Connection connection = DatabaseConnection.forMySqlconnection();
			PreparedStatement preparedstatement = connection.prepareStatement(customerlogin);
			preparedstatement.setString(1, emailid);
			preparedstatement.setString(2, emailid);
			preparedstatement.setInt(3, pin);
			ResultSet resultset = preparedstatement.executeQuery();
			if (resultset.next()) {

				String name = resultset.getString("customer_name");
				String gender = resultset.getString("customer_gender");
				long accountnumber = resultset.getLong("customer_account_number");
				pin = resultset.getInt("customer_pin");
				String status = resultset.getString("status");
				double amount = resultset.getDouble("customer_amount");
				CustomerDetails customerdetails = new CustomerDetails();
				customerdetails.setName(name);
				customerdetails.setGender(gender);
				customerdetails.setAccountnumber(accountnumber);
				customerdetails.setPin(pin);
				customerdetails.setAmount(amount);
				customerdetails.setStatus(status);
				return customerdetails;
			} else {
				return null;
			}

		} catch (ClassNotFoundException | SQLException e) {

			e.printStackTrace();
			return null;
		}

	}

	public boolean selectCustomerDetailsByUsingAccountnoAndPin(long accountno, int pin) {
		try {
			Connection connection = DatabaseConnection.forMySqlconnection();
			PreparedStatement preparedstatement = connection.prepareStatement(select_all_customer_details);
			preparedstatement.setLong(1, accountno);
			preparedstatement.setInt(2, pin);
			ResultSet resultset = preparedstatement.executeQuery();
			if (resultset.next()) {

				return true;
			} else {
				return false;
			}
		} catch (ClassNotFoundException | SQLException e) {

			e.printStackTrace();
			return false;
		}

	}

	public double toCheckBalanceByUsingAccountnoAndPIN(int pin) {
		try {
			Connection connection = DatabaseConnection.forMySqlconnection();
			PreparedStatement preparedstatement = connection.prepareStatement(check_balance);

			preparedstatement.setInt(1, pin);
			ResultSet resultset = preparedstatement.executeQuery();
			if (resultset.next()) {
				CustomerDetails customerdetails = new CustomerDetails();
				double amount = resultset.getDouble("customer_amount");

				return amount;

			} else {
				return 0;
			}
		} catch (ClassNotFoundException | SQLException e) {

			e.printStackTrace();
			return 0;
		}
	}

	public boolean toDebitUpdateMethod(double amount, long accountno) {
		try {
			Connection connection = DatabaseConnection.forMySqlconnection();
			PreparedStatement peparedstatement = connection.prepareStatement(updateDebitAmount);
			peparedstatement.setDouble(1, amount);
			peparedstatement.setLong(2, accountno);
			int result = peparedstatement.executeUpdate();
			if (result > 0) {

				return true;
			} else {
				return false;
			}
		} catch (ClassNotFoundException | SQLException e) {

			e.printStackTrace();
			return false;

		}	
		
	}
	public boolean toUpdatePIN(long accountno,int pin) {
		try {
			Connection connection=
			DatabaseConnection.forMySqlconnection();
			PreparedStatement preparedstatement=connection.prepareStatement(to_update_PIN);
			preparedstatement.setInt(1, pin);
			preparedstatement.setLong(2, accountno);
			int result =
			preparedstatement.executeUpdate();
			if(result>0) {
				return true;
			}
			else {
				return false;
			}
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
			return false;
		}	
	}
	public boolean toCloseAccount(String status,long accountno) {
		try {
			Connection connection=
			DatabaseConnection.forMySqlconnection();
			PreparedStatement preparedstatement=connection.prepareStatement(to_Close_Account);
			preparedstatement.setString(1, status);
			preparedstatement.setLong(2, accountno);
			int result=
			preparedstatement.executeUpdate();
			if(result>0) {
				return true;
			}
			else {
				return false;
			}
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
			return false;
		}
	}
	public boolean toSetAmountZero(long accountno,double amount) {
		try {
			Connection connecton=
			DatabaseConnection.forMySqlconnection();
			PreparedStatement preparedstatement=connecton.prepareStatement(to_set_amount_zero);
			preparedstatement.setDouble(1, amount);
			preparedstatement.setLong(2, accountno);
			int result=
			preparedstatement.executeUpdate();
			if(result!=0) {
				return true;
			}
			else {
				return false;
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
