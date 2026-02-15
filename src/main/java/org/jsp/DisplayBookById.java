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

@WebServlet("/displaybookbyid")
public class DisplayBookById extends HttpServlet {
	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
		HttpSession session = req.getSession(false);

		if (session == null) {
		    resp.sendRedirect("Login.html");
		    return;
		}

        req.getRequestDispatcher("DisplayBookById.html").forward(req, resp);
    }
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession(false);

		if (session == null) {
		    resp.sendRedirect("Login.html");
		    return;
		}

		PrintWriter out=resp.getWriter();
		int bookId=Integer.parseInt(req.getParameter("id"));
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/librarymanagementsystem","root","root");
			PreparedStatement preparedStatement=connection.prepareStatement("SELECT * FROM books WHERE id=?");
			
			preparedStatement.setInt(1, bookId);
			ResultSet resultSet=preparedStatement.executeQuery();
			if(resultSet.next())
			{   out.println("<html><body>");
			    out.println("<table cellpadding='20px' cellspacing='0px' border='2px solid '>");
				
				out.println("<th>Book Id </th>");
				out.println("<th>Book Name </th>");
				out.println("<th>Author </th>");
				out.println("<th>Cost </th>");
				out.println("<th>No.Of.Pages</th>");
				out.println("<tr>");
				out.println("<td>"+resultSet.getInt("id")+"</td>");
				out.println("<td>"+resultSet.getString("name")+"</td>");
				out.println("<td>"+resultSet.getString("author")+"</td>");
				out.println("<td>"+resultSet.getInt("cost")+"</td>");
				out.println("<td>"+resultSet.getInt("noOfPages")+"</td>");
				out.println("</tr>");
				out.println("</table>");
				out.println("</html></body>");
				out.println("<a href='homepage'><button type=\"button\">Home</button></a>");
				
			}
			else {
				RequestDispatcher dispatcher=req.getRequestDispatcher("DisplayBookById.html");
           	   out.println("<h1>No Book found with given Id</h1>");
      			 dispatcher.include(req, resp);
			}
			
			
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
	}

	
	
}
