package org.bank.service;

import java.util.List;

import org.bank.dao_layer.TransactionDAO;
import org.bank.dto_layer.TransactionDetails;

public class TransactionService 
{
	TransactionDAO transactionDAO=new TransactionDAO();
	
	public void addTransactionDetails(TransactionDetails transactionDetails ) 
	{
		boolean details = transactionDAO.insertTransactionDetails(transactionDetails);
		if (details) {
			System.out.println("Transaction Sucessfull");
		} else {
			System.out.println("Server error 500");
		}
	}
	
	public List<TransactionDetails> gettingDetails(int accountnumber) {
		
		return transactionDAO.gettingTransactionDetails(accountnumber);
	}
}
