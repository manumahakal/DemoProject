package co.in.Register;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import co.in.Register.DBconnection.DBconection;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/register")
public class RegisterClass extends HttpServlet{
	@Override
	
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("name1");
		String email = req.getParameter("email");
		String pass = req.getParameter("pass1");
		String gender = req.getParameter("gender");
		String village = req.getParameter("village");
		String Branch  = req.getParameter("branch");
		 
	    PrintWriter out = resp.getWriter();
		String insert="insert into ragister2 values(?,?,?,?,?,?)";
		try {
		Connection con = DBconection.getConnetion();
		PreparedStatement ps = con.prepareStatement(insert);
		ps.setString(1, name);
		ps.setString(2, email);
		ps.setString(3,pass);
		ps.setString(4, gender);
		ps.setString(5, village);
		ps.setString(6, Branch);
		int count = ps.executeUpdate();
		
		if(count>0) {
			resp.setContentType("text/html");
			out.print("<h4 style='color:green'>Registration successfully......</h4>");
			RequestDispatcher rd = req.getRequestDispatcher("/login.html");
			rd.include(req, resp);
		}else {
			out.print("<h4 style='color:red'>fail.....</h4>");
			RequestDispatcher rd = req.getRequestDispatcher("/Register.html");
			rd.include(req, resp);
			
		}
		
		
		}
		catch(Exception e ) {
			e.getMessage();
		}
	}

}
