package com.bank.DTO;

import java.time.LocalDate;
import java.time.LocalTime;

public class TransactionDetails {
  /*transaction_id, transaction_type, transaction_amount, transaction_time, transaction_date, balance_amount, transaction_status, customer_account_number*/
	private int transactionid;
	private String transactiontype;
	private double transactionamount;
	private LocalDate transactiondate;
	private LocalTime transactiontime;
	private double balanceamount;
	private String transactionstatus;
	private long accountnumber;
	
	public TransactionDetails() {
		
	}

	public TransactionDetails(int transactionid, String transactiontype, double transactionamount,
			LocalDate transactiondate, LocalTime transactiontime, double balanceamount, String transactionstatus,
			long accountnumber) {
		super();
		this.transactionid = transactionid;
		this.transactiontype = transactiontype;
		this.transactionamount = transactionamount;
		this.transactiondate = transactiondate;
		this.transactiontime = transactiontime;
		this.balanceamount = balanceamount;
		this.transactionstatus = transactionstatus;
		this.accountnumber = accountnumber;
	}

	public int getTransactionid() {
		return transactionid;
	}

	public void setTransactionid(int transactionid) {
		this.transactionid = transactionid;
	}

	public String getTransactiontype() {
		return transactiontype;
	}

	public void setTransactiontype(String transactiontype) {
		this.transactiontype = transactiontype;
	}

	public double getTransactionamount() {
		return transactionamount;
	}

	public void setTransactionamount(double transactionamount) {
		this.transactionamount = transactionamount;
	}

	public LocalDate getTransactiondate() {
		return transactiondate;
	}

	public void setTransactiondate(LocalDate transactiondate) {
		this.transactiondate = transactiondate;
	}

	public LocalTime getTransactiontime() {
		return transactiontime;
	}

	public void setTransactiontime(LocalTime transactiontime) {
		this.transactiontime = transactiontime;
	}

	public double getBalanceamount() {
		return balanceamount;
	}

	public void setBalanceamount(double balanceamount) {
		this.balanceamount = balanceamount;
	}

	public String getTransactionstatus() {
		return transactionstatus;
	}

	public void setTransactionstatus(String transactionstatus) {
		this.transactionstatus = transactionstatus;
	}

	public long getAccountnumber() {
		return accountnumber;
	}

	public void setAccountnumber(long accountnumber) {
		this.accountnumber = accountnumber;
	}

	@Override
	public String toString() {
		return "TransactionDetails [transactionid=" + transactionid + ", transactiontype=" + transactiontype
				+ ", transactionamount=" + transactionamount + ", transactiondate=" + transactiondate
				+ ", transactiontime=" + transactiontime + ", balanceamount=" + balanceamount + ", transactionstatus="
				+ transactionstatus + ", accountnumber=" + accountnumber + "]";
	}
	
}
