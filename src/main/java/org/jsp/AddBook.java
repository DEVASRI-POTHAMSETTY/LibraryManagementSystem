package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/addbook")
public class AddBook extends HttpServlet{

	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
		
		HttpSession session = req.getSession(false);

        if (session == null) {
            resp.sendRedirect("Login.html");
            return;
        }

        String role = (String) session.getAttribute("role");

        if (!"ADMIN".equals(role) && !"LIBRARIAN".equals(role)) {
            resp.sendRedirect("homepage");
            return;
        }

        req.getRequestDispatcher("AddBook.html").forward(req, resp);
    }
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession(false);

        if (session == null) {
            resp.sendRedirect("Login.html");
            return;
        }

        String role = (String) session.getAttribute("role");

        if (!"ADMIN".equals(role) && !"LIBRARIAN".equals(role)) {
            resp.sendRedirect("homepage");
            return;
        }
		
		int bookId=Integer.parseInt(req.getParameter("id"));
		String bookName=req.getParameter("name");
		String bookAuthor=req.getParameter("author");
		int bookCost=Integer.parseInt(req.getParameter("cost"));
		int bookNoOfPages=Integer.parseInt(req.getParameter("noOfPages"));
	    PrintWriter out=resp.getWriter();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/librarymanagementsystem","root","root");
			PreparedStatement preparedStatement=connection.prepareStatement("INSERT INTO books VALUES(?,?,?,?,?)");
			preparedStatement.setInt(1,bookId);
			preparedStatement.setString(2,bookName);
			preparedStatement.setString(3,bookAuthor);
			preparedStatement.setInt(4,bookCost);
			preparedStatement.setInt(5,bookNoOfPages);
			
			preparedStatement.executeUpdate();
			out.println("<h1>Inserted Successfully</h1>");
			out.println("<a href='homepage'><button type=\"button\">Home</button></a>");
			
			
			
			
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}

}
