package com.adv_java;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class AdminBookManagerServlet
 */
@WebServlet("/AdminBookManagerServlet")
public class AdminBookManagerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminBookManagerServlet() {
        super();
        // TODO Auto-generated constructor stub
    
    }
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Manage Books</title>");
        out.println("<style>/* styling omitted for brevity */</style></head><body>");
        out.println("<h2>Admin - Manage Books</h2>");
        out.println("<a href='addBook.html'>Add New Book</a><br><br>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            final String URL ="jdbc:mysql://localhost:3306/library_db?user=root&password=123456";
            Connection conn = DriverManager.getConnection(URL);
           
            String sql = "SELECT * FROM books";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            out.println("<table border='1'>");
            out.println("<tr><th>ID</th><th>Title</th><th>Author</th><th>Category</th><th>Availability</th><th>Actions</th></tr>");
            while (rs.next()) {
                int bookid = rs.getInt("bookid");
                out.println("<tr>");
                out.println("<td>" + bookid + "</td>");
                out.println("<td>" + rs.getString("title") + "</td>");
                out.println("<td>" + rs.getString("author") + "</td>");
                out.println("<td>" + rs.getString("category") + "</td>");
                out.println("<td>" + rs.getString("availability") + "</td>");
                out.println("<td>");
                out.println("<form action='EditBookServlet' method='get' style='display:inline;'>");
                out.println("<input type='hidden' name='bookid' value='" + bookid + "'>");
                out.println("<input type='submit' value='Edit'>");
                out.println("</form>");
                out.println("<form action='DeleteBookServlet' method='post' style='display:inline;'>");
                out.println("<input type='hidden' name='bookid' value='" + bookid + "'>");
                out.println("<input type='submit' value='Delete' onclick='return confirm(\"Delete this book?\")'>");
                out.println("</form>");
                out.println("</td>");
                out.println("</tr>");
            }

            out.println("</table>");
            rs.close();
            ps.close();
            conn.close();
            
        } catch (Exception e) {
            out.println("<p>Error: " + e.getMessage() + "</p>");
        }

        out.println("</body></html>");
        
        
        }
}
