package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/removebyid")
public class RemoveBookById extends HttpServlet {
	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.getRequestDispatcher("RemoveBookById.html").forward(req, resp);
    }
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int bookId=Integer.parseInt(req.getParameter("id"));
		PrintWriter out=resp.getWriter();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/librarymanagementsystem","root","root");
			PreparedStatement preparedStatement=connection.prepareStatement("DELETE FROM books WHERE id=?");
			preparedStatement.setInt(1, bookId);
			int rows=preparedStatement.executeUpdate();
			if(rows!=0) {
				
				out.println("<h1>Deleted Successfully</h1>");
				out.println("<a href='homepage'><button type=\"button\">Home</button></a>");
				
			}
			else {
				out.println("<h1>No Book Found with given Id</h1>");
				out.println("<a href='homepage'><button type=\"button\">Home</button></a>");
				req.getRequestDispatcher("RemoveBookById.html").include(req, resp);
			}
			
			
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		
		
	}

	
}
