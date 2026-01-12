package com.revature.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BankDAO {

	
	public void registerUser(String ID,String fname, String lname, long mob, String email, String password, String address,float balance) {
		// TODO Auto-generated method stub
		System.out.println("Atthe Start of registerUser method ...");
		String connectionURL = "jdbc:oracle:thin:@localhost:1521:XE";
		String userName = "scott";	String passWord = "tiger";
		// path of the OracleDriver class
		//"C:\oraclexe\app\oracle\product\10.2.0\server\jdbc\lib\ojdbc14.jar"
		String jdbcDriver = "oracle.jdbc.driver.OracleDriver";
		String sqlQuery = "INSERT INTO users Values (?,?,?,?,?,?,?,?)";
		System.out.println("Before Try Block of registerUser method ...");
		try {
				Class.forName(jdbcDriver);
			
			// Establish connection with Database
			
			Connection con =
					DriverManager.getConnection(connectionURL,userName,passWord);
			
			PreparedStatement	pstmt = con.prepareStatement(sqlQuery);
			pstmt.setString(1,ID);
			pstmt.setString(2,fname);
			pstmt.setString(3,lname);
			pstmt.setLong(4,mob);
			pstmt.setString(5,email);
			pstmt.setString(6, password);
			pstmt.setString(7, address);
			pstmt.setFloat(8, balance);
			int i = pstmt.executeUpdate();
			System.out.println(i +" User is Created");
			
			con.close();
			
		}
		catch(Exception e) {
			e.printStackTrace();
			
		}
		
	}

	public boolean LoginUser(String email, String password) {
		// TODO Auto-generated method stub
		
		String connectionURL = "jdbc:oracle:thin:@localhost:1521:XE";
		String userName = "scott";	String passWord = "tiger";
		String jdbcDriver = "oracle.jdbc.driver.OracleDriver";
		String sqlQuery = "select * from users WHERE email = ? AND password =?" ;
		boolean status = false;
		try {
				Class.forName(jdbcDriver);
			
			// Establish connection with Database
			
			Connection con =
					DriverManager.getConnection(connectionURL,userName,passWord);
			
			PreparedStatement	pstmt = con.prepareStatement(sqlQuery);
			
			pstmt.setString(1,email);
			pstmt.setString(2, password);
			
			ResultSet rs = pstmt.executeQuery();
			
			System.out.println("the vertification is over");
			
			if(rs.next()) {
				status=true;
				System.out.println("satus is becomes true");
			}
			else {
				System.out.println(" verify the deatils which we enetered");
			}
			
			con.close();
			
		}
		catch(Exception e) {
			e.printStackTrace();
			
		}
		return status;
	}

	public float Balancedao(String password) {
		// TODO Auto-generated method stub
		
		
		float balance = 0;
		
		String connectionURL = "jdbc:oracle:thin:@localhost:1521:XE";
		String userName = "scott";	String passWord = "tiger";
		String jdbcDriver = "oracle.jdbc.driver.OracleDriver";
		String sqlQuery = "select balance from users WHERE password = ?" ;
	   
	    try {
	        Class.forName(jdbcDriver);

	        Connection con = DriverManager.getConnection(connectionURL, userName, passWord);

	        PreparedStatement pstmt = con.prepareStatement(sqlQuery);
	        pstmt.setString(1, password);

	        ResultSet rs = pstmt.executeQuery();

	        if (rs.next()) {
	            balance = rs.getFloat("balance");
	        } else {
	            System.out.println("No user found with given ID");
	        }

	        con.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return balance;
	}

	public boolean depositAmount(int userId, double amount) {
		// TODO Auto-generated method stub
		return false;
	}
	}