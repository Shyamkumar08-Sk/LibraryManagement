package com.wipro.book.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

	private static Connection con;
	
	public static Connection getDBConnection(){
		if(con == null) {
			try {
				Class.forName("oracle.jdbc.driver.OracleDriver");
				String user ="shyama";
				String password ="shyama";
				String url = "jdbc:oracle:thin:@localhost:1521:XE";				
				con = DriverManager.getConnection(url,user,password);
				
				
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		}
		return con;

	}

}