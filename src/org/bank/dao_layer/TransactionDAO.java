package org.bank.dao_layer;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.bank.dto_layer.TransactionDetails;
import org.bank.util.JdbcConnections;

public class TransactionDAO {
	private static final String insert = "insert into transaction_details(Transaction_Type, Transaction_Amount, "
			+ "Transaction_Date, Transaction_Time, Account_Number, Balance_Amount, R_Account_Number)"
			+ "values (?,?,?,?,?,?,?)";
	private static final String getting_transaction_details = "select * from transaction_details where Account_Number=?";

	public boolean insertTransactionDetails(TransactionDetails transactionDetails) {

		try {
			Connection connection = JdbcConnections.forMySqlConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(insert);
			preparedStatement.setString(1, transactionDetails.getTransactiontype());
			preparedStatement.setDouble(2, transactionDetails.getTransactionamount());
			preparedStatement.setDate(3, Date.valueOf(transactionDetails.getTransactiondate()));
			preparedStatement.setTime(4, Time.valueOf(transactionDetails.getTransactiontime()));
			preparedStatement.setInt(5, transactionDetails.getAccountnumber());
			preparedStatement.setDouble(6, transactionDetails.getBalanceamount());
			preparedStatement.setInt(7, transactionDetails.getRaccountnumber());
			int result = preparedStatement.executeUpdate();
			if (result != 0) {
				return true;
			} else {
				return false;
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public List<TransactionDetails> gettingTransactionDetails(int accountnumber) {

		try {
			Connection connection = JdbcConnections.forMySqlConnection();
			PreparedStatement statement = connection.prepareStatement(getting_transaction_details);
			statement.setInt(1, accountnumber);
			ResultSet resultSet = statement.executeQuery();
			List<TransactionDetails> transactionDetails = new ArrayList<TransactionDetails>();
			if (resultSet.isBeforeFirst()) {
				while (resultSet.next()) {

					TransactionDetails transactionDetails2 = new TransactionDetails();
					transactionDetails2.setBalanceamount(resultSet.getDouble("Balance_Amount"));
					transactionDetails2.setRaccountnumber(resultSet.getInt("R_Account_Number"));
					transactionDetails2.setTransactionamount(resultSet.getInt("Transaction_Amount"));
				transactionDetails2.setTransactiondate(resultSet.getDate("Transaction_Date").toLocalDate());
				transactionDetails2.setTransactiontime(resultSet.getTime("Transaction_Time").toLocalTime());
					transactionDetails2.setTransactiontype(resultSet.getString("Transaction_Type"));
					transactionDetails.add(transactionDetails2);
				}
				return transactionDetails;
			} else {
				return null;
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return null;
		}

	}
}
