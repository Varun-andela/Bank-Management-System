package com.bank.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.bank.DTO.CustomerDetails;
import com.bank.util.DatabaseConnection;

public class AdminDAO {
	private final static String adminLogin="select * from admindetails where emailid=?and password=?";
	private final static String selectall="select * from customer_details";
	private final static String closingstatus="select * from customer_details where status='closing'";
	private final static String updateAccountNumberAndPin="update customer_details set customer_account_number=? and customer_pin=?  where status='pending'";
	private final static String toclosetheaccount="delete from customer_details where status=?";
	
	public boolean selectAdminDetailsByUsingEmailidAndPassword(String emailid,String password) {
		try {
			Connection connection=DatabaseConnection.forMySqlconnection();
			PreparedStatement preparestatement=connection.prepareStatement(adminLogin);
			preparestatement.setString(1, emailid);
			preparestatement.setString(2, password);
			ResultSet resultset=preparestatement.executeQuery();
			if(resultset.isBeforeFirst()) {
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
	public void getAllCustomerDetails() {
		/*customer_id, customer_name, customer_emailid, customer_mobile_number, 
		 * customer_aadhar_number, customer_address, customer_gender, customer_account_number,
		 *  customer_pin, customer_amount, status*/
		try {
			Connection connection=DatabaseConnection.forMySqlconnection();
			PreparedStatement preparedstatement=connection.prepareStatement(selectall);
			ResultSet resultset= preparedstatement.executeQuery();
			if(resultset.isBeforeFirst()) {
				while(resultset.next()) {
					System.out.println("Customer Name "+resultset.getString("customer_name"));
					System.out.println("customer emaild "+resultset.getString("customer_emailid"));
					System.out.println("customer Mobile number "+resultset.getLong("customer_mobile_number"));
				}
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
			
		}
	}
	public void getAllCustomerClosing() {
		try {
			Connection connection=DatabaseConnection.forMySqlconnection();
			PreparedStatement preparedstatement=connection.prepareStatement(closingstatus);
			ResultSet resultset= preparedstatement.executeQuery();
			if(resultset.isBeforeFirst()) {
				while(resultset.next()) {
					System.out.println("Customer Name "+resultset.getString("customer_name"));
					System.out.println("customer emaild "+resultset.getString("customer_emailid"));
					System.out.println("customer Mobile number "+resultset.getLong("customer_mobile_number"));
					System.out.println("Customer Aadhar Number :"+resultset.getLong("customer_aadhar_number"));
					System.out.println("customer Status :"+resultset.getString("status"));
				}
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
			
		}

	}
	public void setAccountNoAndPin(long accountno,int accountpin) {
		Connection connection;
		try {
			connection = DatabaseConnection.forMySqlconnection();
			PreparedStatement preparedstatement=connection.prepareStatement(updateAccountNumberAndPin);
			preparedstatement.setLong(1, accountno);
			preparedstatement.setInt(2, accountpin);
			preparedstatement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	public void getAllCustomerWithAccountNo() {
		try {
			Connection connection=DatabaseConnection.forMySqlconnection();
			PreparedStatement preparedstatement=connection.prepareStatement(selectall);
			ResultSet resultset= preparedstatement.executeQuery();
			if(resultset.isBeforeFirst()) {
				while(resultset.next()) {
					System.out.println("Customer Name "+resultset.getString("customer_name"));
					System.out.println("customer emaild "+resultset.getString("customer_emailid"));
					System.out.println("customer Mobile number "+resultset.getLong("customer_mobile_number"));
					System.out.println("Customer Aadhar Number :"+resultset.getLong("customer_aadhar_number"));
					System.out.println("Customer Account Number :"+resultset.getLong("customer_account_number"));
					System.out.println("Customer Pin "+resultset.getInt("customer_pin"));
					System.out.println("customer Status :"+resultset.getString("status"));
					System.out.println("---------------------------------------------------------");
				}
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
			
		}

	}
	public boolean toCloseTheAccounts(String status ) {
		try {
			Connection connection=
			DatabaseConnection.forMySqlconnection();
			PreparedStatement preparedstatement=connection.prepareStatement(toclosetheaccount);
			preparedstatement.setString(1, status);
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



















