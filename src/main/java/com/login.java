package com;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login")

public class login extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String name = request.getParameter("username");
		String password = request.getParameter("password");

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/secondtry",
					"root",
					"Dinesh156");

			PreparedStatement pd = con.prepareStatement(
					"select * from users where username=? and password=?");

			pd.setString(1, name);
			pd.setString(2, password);

			ResultSet rs = pd.executeQuery();

			if (rs.next()) {

				response.sendRedirect("home.html");

			} else {

				response.sendRedirect("signup.html");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
}