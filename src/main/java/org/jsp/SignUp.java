
package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/signup")
public class SignUp extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		String name = req.getParameter("name");

		long number = Long.parseLong(req.getParameter("number"));
		String role=req.getParameter("role");

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/librarymanagementsystem", "root",
					"root");
			PreparedStatement preparedStatement=connection.prepareStatement("INSERT INTO hr VALUES(?,?,?,?,?)");
			preparedStatement.setString(1, email);
			preparedStatement.setString(2, password);
			preparedStatement.setLong(3, number);
			preparedStatement.setString(4, name);
			preparedStatement.setString(5,role);
			
			
			preparedStatement.executeUpdate();
			
			resp.sendRedirect(req.getContextPath() + "/Login.html");
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
			resp.getWriter().println("Error: " + e.getMessage());
		
		}

	}
}
