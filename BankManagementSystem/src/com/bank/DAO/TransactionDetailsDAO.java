

package com.bank.DAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import com.bank.DTO.TransactionDetails;
import com.bank.util.DatabaseConnection;

public class TransactionDetailsDAO {

/*transaction_id, transaction_type, transaction_amount, transaction_time, transaction_date, balance_amount, transaction_status, customer_account_number*/
	private final static String insert_transaction_details="insert into transaction_details(transaction_type, transaction_amount, transaction_time, transaction_date, balance_amount, transaction_status, customer_account_number) values(?,?,?,?,?,?,?)";
	
	private final static String to_checkStatement="select * from transaction_details where customer_account_number=?";
	

	public boolean insertTransactionDetails(TransactionDetails transactiondetails) {
		try {
			Connection connection=
			DatabaseConnection.forMySqlconnection();
			PreparedStatement preparedstatement=connection.prepareStatement(insert_transaction_details);
			preparedstatement.setString(1, transactiondetails.getTransactiontype());
			preparedstatement.setDouble(2, transactiondetails.getTransactionamount());
			preparedstatement.setTime(3, Time.valueOf(transactiondetails.getTransactiontime()));
			preparedstatement.setDate(4, Date.valueOf(transactiondetails.getTransactiondate()));
			preparedstatement.setDouble(5, transactiondetails.getBalanceamount());
			preparedstatement.setString(6, transactiondetails.getTransactionstatus());
			preparedstatement.setLong(7, transactiondetails.getAccountnumber());
			int result= preparedstatement.executeUpdate();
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
	public List<TransactionDetails> toCheckStatement(long accountno) {
		List<TransactionDetails> tl=new ArrayList<TransactionDetails>();
		try {
			Connection connection=
			DatabaseConnection.forMySqlconnection();
			PreparedStatement preparedstatement=connection.prepareStatement(to_checkStatement);
			preparedstatement.setLong(1, accountno);
			ResultSet resultset=
			preparedstatement.executeQuery();
			
/*transaction_id, transaction_type, transaction_amount, transaction_time, transaction_date, balance_amount, transaction_status,
 *  customer_account_number*/
				while(resultset.next()) {
					TransactionDetails transactiondetails=new TransactionDetails();
					String type=resultset.getString("transaction_type");
					double amount=resultset.getDouble("transaction_amount");
					LocalTime time=resultset.getObject("transaction_time",LocalTime.class);
					LocalDate date=resultset.getObject("transaction_date",LocalDate.class);
					double balanceamount=resultset.getDouble("balance_amount");
					String status=resultset.getString("transaction_status");
					long transactionaccountno=resultset.getLong("customer_account_number");
					transactiondetails.setAccountnumber(transactionaccountno);
					transactiondetails.setBalanceamount(balanceamount);
					transactiondetails.setTransactionamount(amount);
					transactiondetails.setTransactiontime(time);
					transactiondetails.setTransactiondate(date);
					transactiondetails.setTransactionstatus(status);
					transactiondetails.setTransactiontype(type);
					tl.add(transactiondetails);
						
				}
			
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
			
		}
		return tl;
	}
	
}
