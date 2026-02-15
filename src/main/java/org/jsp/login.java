package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/login")
public class login extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		PrintWriter out=resp.getWriter();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/librarymanagementsystem","root","root");
			PreparedStatement statement=connection.prepareStatement("SELECT * FROM hr WHERE email=?");
			statement.setString(1,email);
			ResultSet resultSet=statement.executeQuery();
			if(resultSet.next())
			{
				String dbPassword=resultSet.getString("password");
				if (dbPassword.equals(password)) {
					String name = resultSet.getString("name");
					
					
			
					HttpSession session = req.getSession();
					session.setAttribute("name", name);
					session.setAttribute("password", password);
					session.setAttribute("email", email);
					long number = resultSet.getLong("number");
					session.setAttribute("number", number);
					
					RequestDispatcher dispatcher = req.getRequestDispatcher("homepage?name=" + name);// php,html,jsp,servlet
					dispatcher.forward(req, resp);
				} else {
					RequestDispatcher dispatcher = req.getRequestDispatcher("Login.html");
					out.println("<h1>Invalid Password</h1>");
					dispatcher.include(req, resp);
				}
			} else {
				RequestDispatcher dispatcher = req.getRequestDispatcher("Login.html");
				out.println("<h1>Invalid Email</h1>");
				dispatcher.include(req, resp);
			
			}
			
			
			
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		
	}
 
	
	
}
