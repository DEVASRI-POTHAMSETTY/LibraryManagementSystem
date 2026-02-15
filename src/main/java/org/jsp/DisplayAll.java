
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

@WebServlet("/display_all")
public class DisplayAll extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession(false);

		if (session == null) {
		    resp.sendRedirect("Login.html");
		    return;
		}

		PrintWriter out = resp.getWriter();
		out.println("<html>");
		out.println("<body>");

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			String url = "jdbc:mysql://localhost:3306/librarymanagementsystem";
			String user = "root";
			String password = "root";

			Connection connection = DriverManager.getConnection(url, user, password);
			String query = "SELECT * FROM books";
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			ResultSet resultSet = preparedStatement.executeQuery();
			out.println("<html><body>");
		    out.println("<table cellpadding='20px' cellspacing='0px' border='2px solid '>");
			out.println("<tr>");
			out.println("<th>Book Id </th>");
			out.println("<th>Book Name </th>");
			out.println("<th>Author </th>");
			out.println("<th>Cost </th>");
			out.println("<th>No.Of.Pages</th>");
			out.println("<th>Delete</th>");
			out.println("<th>Update</th>");
			out.println("</tr>");
			if (resultSet.next()) {
				do {
					int book_id = resultSet.getInt("id");
					
					out.println("<tr>");
					out.println("<td>"+resultSet.getInt("id")+"</td>");
					out.println("<td>"+resultSet.getString("name")+"</td>");
					out.println("<td>"+resultSet.getString("author")+"</td>");
					out.println("<td>"+resultSet.getInt("cost")+"</td>");
					out.println("<td>"+resultSet.getInt("noOfPages")+"</td>");
					out.println("<td>");
					out.println("<form action='delete' method='get'>");
					out.println("<input type='hidden' name='id' value='" + book_id + "'>");
					out.println("<button>Delete</button>");
					out.println("</form>");
					out.println("</td>");
					out.println("<td>");
					out.println("<form action='update' method='get'>");
					out.println("<input type='hidden' name='id' value='" + book_id + "'>");
					out.println("<button>Update</button>");
					out.println("</form>");
					out.println("</td>");

					out.println("</tr>");
					
					
				} while (resultSet.next());
			} else {
				out.println("<h1> Books Are not available at the movement try again later</h1>");
			}
			out.println("</table>");
			out.println("</html></body>");
			out.println("<a href='homepage'><button type=\"button\">Home</button></a>");
			

		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		out.println("</body>");
		out.println("</html>");
	}

}
