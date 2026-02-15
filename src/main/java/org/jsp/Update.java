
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
import javax.servlet.http.HttpSession;

@WebServlet("/update")
public class Update extends HttpServlet {

    @Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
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
    	resp.sendRedirect("Update.html");
	}

	@Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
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
	        
        int id = Integer.parseInt(req.getParameter("id"));
        String bookname = req.getParameter("bookname");
        String author = req.getParameter("author");
        int cost = Integer.parseInt(req.getParameter("cost"));
        int noOfPages=Integer.parseInt(req.getParameter("noOfPages"));

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/librarymanagementsystem",
                    "root", "root");

            PreparedStatement ps = connection.prepareStatement(
                    "UPDATE books SET name=?, author=?, cost=? ,noOfPages=? WHERE id=?");

            ps.setString(1, bookname);
            ps.setString(2, author);
            ps.setInt(3, cost);
            ps.setInt(4, noOfPages);
            ps.setInt(5, id);

            ps.executeUpdate();

            resp.sendRedirect("homepage");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
