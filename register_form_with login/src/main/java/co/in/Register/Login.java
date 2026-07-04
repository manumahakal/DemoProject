package co.in.Register;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import co.in.model.Attribute;

import co.in.Register.DBconnection.DBconection;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class Login extends HttpServlet {
      @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("name2");
        String passw = req.getParameter("pass2");
           PrintWriter out = resp.getWriter();
         try {
        	 Connection con = DBconection.getConnetion();
        	 PreparedStatement ps = con.prepareStatement("select * from ragister2 where email=? and password=?");
        	 ps.setString(1,username);
        	 ps.setString(2, passw);
        	 ResultSet rs = ps.executeQuery();
        	 if(rs.next()) {
        		 Attribute a = new Attribute();
        		 a.setName(rs.getString("name"));
        		 a.setEmail(rs.getString("email"));
        		 a.setGender(rs.getString("gender"));
        		 a.setVillage(rs.getString("village"));
        		 
        		HttpSession session = req.getSession();
        		session.setAttribute("name",a);
        		resp.setContentType("text/html");
        		RequestDispatcher rd = req.getRequestDispatcher("/profile.jsp");
        		rd.include(req, resp);
        		
        	 }else {
        		 resp.setContentType("text/html");
        		 out.print("<h5 style='color:red'>your Account not exists...</h5>");
         		RequestDispatcher rd = req.getRequestDispatcher("/login.html");
         		rd.include(req, resp);
        		 
        	 }
         }
         catch(Exception e) {
        	  out.print(e.getMessage());
         }
    }
}
