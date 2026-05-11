package com;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class signup
 */
@WebServlet("/signup")
public class signup extends HttpServlet {
	
	protected void doPost(HttpServletRequest request , HttpServletResponse response) throws ServletException ,IOException {
		String name = request.getParameter("fullname");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/secondtry",
					"root",
					"Dinesh156");
			
			PreparedStatement pd = con.prepareStatement(
					"insert into users (username,email,password) values(?,?,?)");
			
			pd.setString(1, name);
			pd.setString(2 , email);
			pd.setString(3, password);
			
			pd.executeUpdate();
			response.sendRedirect("home.html");
				
			
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
}
