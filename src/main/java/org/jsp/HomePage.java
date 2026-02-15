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

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession(false);

        if (session == null) {
            resp.sendRedirect("Login.html");
            return;
        }

        String name = (String) session.getAttribute("name");
        String role = (String) session.getAttribute("role");

        PrintWriter out = resp.getWriter();

        out.println("<html><body>");
        out.println("<h1>Hi " + name + "</h1>");

        // ADMIN
        if ("ADMIN".equals(role)) {

            out.println("<a href='addbook'><button>Add Book</button></a><br><br>");
            out.println("<a href='displaybookbyid'><button>Display Book By ID</button></a><br><br>");
            out.println("<a href='removebyid'><button>Remove Book By ID</button></a><br><br>");
            out.println("<a href='display_all'><button>Display All</button></a><br><br>");
            out.println("<a href='update'><button>Update Book</button></a><br><br>");

        }

        // LIBRARIAN
        else if ("LIBRARIAN".equals(role)) {

            out.println("<a href='addbook'><button>Add Book</button></a><br><br>");
            out.println("<a href='displaybookbyid'><button>Display Book By ID</button></a><br><br>");
            out.println("<a href='display_all'><button>Display All</button></a><br><br>");
            out.println("<a href='update'><button>Update Book</button></a><br><br>");

        }

        // STUDENT
        else if ("STUDENT".equals(role)) {

            out.println("<a href='displaybookbyid'><button>Display Book By ID</button></a><br><br>");
            out.println("<a href='display_all'><button>Display All</button></a><br><br>");

        }

        out.println("</body></html>");
    }
}

