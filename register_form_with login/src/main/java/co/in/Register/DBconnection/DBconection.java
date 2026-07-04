package co.in.Register.DBconnection;

import java.sql.Connection;
import java.sql.DriverManager;

import jakarta.servlet.http.HttpServlet;

public class DBconection extends HttpServlet{
	
	public static Connection getConnetion() {
		Connection con =null;
		 try {
			 Class.forName("com.mysql.cj.jdbc.Driver");
			 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","raviraj");
		 }
		 catch(Exception e ) {
			 
		 }
		return con;
	}

}
