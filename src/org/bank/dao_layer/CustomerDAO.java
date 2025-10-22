package org.bank.dao_layer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.bank.dto_layer.CustomerDetails;
//import org.bank.service.AdminService;
import org.bank.service.CustomerService;
import org.bank.util.JdbcConnections;

public class CustomerDAO {
	private static final String insert_customer_details = "insert into customer_details "
			+ "(Customer_Name, Customer_Email_Id, Customer_Mobile_Number, Customer_Pan_Number, "
			+ "Customer_Aadhar_Number, Customer_Gender, Customer_Date_Of_Birth, Customer_Address, "
			+ "Customer_Amount, Customer_Status) values(?,?,?,?,?,?,?,?,?,?)";

	private static final String select_all_customers = "select * from customer_details";

	private static final String select_by_using_status = "select * from customer_details where Customer_Status=?";
	 
	private static final String set_values_by_using_emailid="update customer_details set Customer_Account_Number=?,"
			+ "Customer_PIN=?,Customer_IFSC_Code=?,Customer_Status=? where Customer_Email_Id=?";
	
	private static final String customer_details_by_using_mobileNumber_Or_emailid="select * from customer_details where"
			+ " Customer_Email_Id=? or Customer_Mobile_Number=?";
	
	private static final String select_customer_details_by_Using_accountnumber="select * from customer_details "
			+ "where Customer_Account_Number=? and (Customer_Email_Id=? or Customer_Mobile_Number=?)";
	
	private static final String update_customer_balance="update customer_details set Customer_Amount=? where Customer_Account_Number=?";
	
	private static final String update_customer_pin="update customer_details set Customer_PIN=? where "
			+ "Customer_Account_Number=?";
	
	
	public boolean insertCustomerDetails(CustomerDetails customerDetails) {
		// insertion
		try {

			Connection connection = JdbcConnections.forMySqlConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(insert_customer_details);

			preparedStatement.setString(1, customerDetails.getCustomername());
			preparedStatement.setString(2, customerDetails.getEmailid());
			preparedStatement.setLong(3, customerDetails.getCustomermobilenumber());
			preparedStatement.setString(4, customerDetails.getPannumber());
			preparedStatement.setLong(5, customerDetails.getAadharnumber());
			preparedStatement.setString(6, customerDetails.getGender());
			preparedStatement.setDate(7, customerDetails.getDateofbirth());
			preparedStatement.setString(8, customerDetails.getAddress());
			preparedStatement.setDouble(9, customerDetails.getAmount());
			preparedStatement.setString(10, "Pending");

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

	public List<CustomerDetails> getAllCustomerDetails() {
		try {
			Connection connection = JdbcConnections.forMySqlConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(select_all_customers);
			ResultSet resultSet = preparedStatement.executeQuery();
			List<CustomerDetails> listofcustomers = new ArrayList<CustomerDetails>();
			if (resultSet.isBeforeFirst()) {
				while (resultSet.next()) {
					CustomerDetails customerDetails = new CustomerDetails();
					customerDetails.setCustomerid(resultSet.getInt("Customer_Id"));
					customerDetails.setCustomername(resultSet.getString("Customer_Name"));
					customerDetails.setAadharnumber(resultSet.getLong("Customer_Aadhar_Number"));
					customerDetails.setEmailid(resultSet.getString("Customer_Email_Id"));
					customerDetails.setCustomermobilenumber(resultSet.getLong("Customer_Mobile_Number"));
					customerDetails.setPannumber(resultSet.getString("Customer_Pan_Number"));
					customerDetails.setStatus(resultSet.getString("Customer_Status"));
					customerDetails.setAmount(resultSet.getDouble("Customer_Amount"));
					listofcustomers.add(customerDetails);
				}
				return listofcustomers;
			} else {
				return null;
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}

	public List<CustomerDetails> selectCustomerDetailsByUsingStatus() {

		try {
			Connection connection = JdbcConnections.forMySqlConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(select_by_using_status);
			preparedStatement.setString(1, "Pending");
			ResultSet resultSet = preparedStatement.executeQuery();
			List<CustomerDetails> listofcustomersdetails = new ArrayList<CustomerDetails>();
			if (resultSet.isBeforeFirst()) {
				while (resultSet.next()) {
					CustomerDetails customerDetails = new CustomerDetails();
					customerDetails.setCustomerid(resultSet.getInt("Customer_Id"));
					customerDetails.setCustomername(resultSet.getString("Customer_Name"));
					customerDetails.setAadharnumber(resultSet.getLong("Customer_Aadhar_Number"));
					customerDetails.setEmailid(resultSet.getString("Customer_Email_Id"));
					customerDetails.setCustomermobilenumber(resultSet.getLong("Customer_Mobile_Number"));
					customerDetails.setPannumber(resultSet.getString("Customer_Pan_Number"));
					customerDetails.setGender(resultSet.getString("Customer_Gender"));
					customerDetails.setDateofbirth(resultSet.getDate("Customer_Date_Of_Birth"));
					customerDetails.setStatus(resultSet.getString("Customer_Status"));
					customerDetails.setAddress(resultSet.getString("Customer_Address"));
					customerDetails.setAmount(resultSet.getDouble("Customer_Amount"));
					listofcustomersdetails.add(customerDetails);
				}
				return listofcustomersdetails;
			} else {
				return null;
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}

	public boolean setValuesByUsingEmailid(CustomerDetails details)
	{
		try {
			Connection connection=JdbcConnections.forMySqlConnection();
			PreparedStatement statement = connection.prepareStatement(set_values_by_using_emailid);
			statement.setLong(1, details.getAccountnumber());
			statement.setInt(2, details.getPinnumber());
			statement.setString(3, details.getIfsccode());
			statement.setString(4, details.getStatus());
			statement.setString(5, details.getEmailid());
			int executeUpdate = statement.executeUpdate();
			if (executeUpdate != 0) {
				return true;
			} else {
				return false;
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	
	public CustomerDetails selectByUsingEmailidorMobileNumber(String data)
	{
		try {
			Connection connection = JdbcConnections.forMySqlConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(customer_details_by_using_mobileNumber_Or_emailid);
			preparedStatement.setString(1, data);
			preparedStatement.setString(2, data);
			ResultSet resultSet = preparedStatement.executeQuery();
			if(resultSet.next())
			{
				CustomerDetails customerDetails=new CustomerDetails();
				customerDetails.setAmount(resultSet.getDouble("Customer_Amount"));
				customerDetails.setPinnumber(resultSet.getInt("Customer_PIN"));
				customerDetails.setStatus(resultSet.getString("Customer_Status"));
				customerDetails.setAccountnumber(resultSet.getLong("Customer_Account_Number"));
				return customerDetails;
			}
			else {
				return null;
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	public CustomerDetails selectCustomerDetailsByUsingAccountNumber(int accountnumber,String emailOrMobileNo) {
		
		try {
			Connection connection = JdbcConnections.forMySqlConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(select_customer_details_by_Using_accountnumber);
			preparedStatement.setInt(1, accountnumber);
			preparedStatement.setString(2, emailOrMobileNo);
		    preparedStatement.setString(3, emailOrMobileNo);
			ResultSet resultSet = preparedStatement.executeQuery();
			if(resultSet.next()) {
				CustomerDetails customerDetails=new CustomerDetails();
				customerDetails.setAmount(resultSet.getDouble("Customer_Amount"));
				return customerDetails;
			}
			else {
				return null;
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}
	
	
	public boolean updateCustomerAmount(double amount,int accountnumber) {
		try {
			Connection connection = JdbcConnections.forMySqlConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(update_customer_balance);
			preparedStatement.setDouble(1, amount);
			preparedStatement.setInt(2, accountnumber);
			int result = preparedStatement.executeUpdate();
			if(result!=0)
			{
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
	
	public boolean updatePinNumberByUsingEmailidOrMobileNo(int pin,long accountnumber) {
		
		try {
			Connection connection = JdbcConnections.forMySqlConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(update_customer_pin);
			preparedStatement.setInt(1, pin);
			preparedStatement.setLong(2, accountnumber);
//		    preparedStatement.setLong(3, emailOrPhone);
		    int result = preparedStatement.executeUpdate();
		    if(result!=0)
		    {
		    	return true;
		    }
		    else
		    	return false;
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
}
