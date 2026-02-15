package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/homepage")
public class HomePage extends HttpServlet {
	
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doPost(req, resp); 
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter out = resp.getWriter();
		
	    HttpSession session=req.getSession();
		
		String name =(String) session.getAttribute("name");


		out.print("<html>");
		out.print("<body>");
		out.print("<h1>Hi...." + name + "</h1>");
		out.println("<a href='addbook'><button>Add Book</button></a><br><br>");
		out.println("<a href='displaybookbyid'><button>Display Book By ID</button></a><br><br>");
		out.println("<a href='removebyid'><button>Remove Book By ID</button></a><br><br>");
		out.println("<a href='display_all'><button>Display All</button></a><br><br>");
		out.println("<a href='update'><button>Update Book</button></a><br><br>");
		out.print("</body>");
		out.print("</html>");
		
	}
}