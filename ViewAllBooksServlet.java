package com.adv_java;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Servlet implementation class ViewAllBooksServlet
 */
@WebServlet("/ViewAllBooksServlet")
public class ViewAllBooksServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ViewAllBooksServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	
		 response.setContentType("text/html");
	        PrintWriter out = response.getWriter();

	        out.println("<html><head><title>All Books</title></head><body>");
	        out.println("<h2>Library Inventory</h2>");

	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            final String URL ="jdbc:mysql://localhost:3306/library_db?user=root&password=123456";
	            Connection conn = DriverManager.getConnection(URL);
	           
	            String sql = "SELECT * FROM books";
	            PreparedStatement ps = conn.prepareStatement(sql);
	            ResultSet rs = ps.executeQuery();

	            out.println("<table border='1'>");
	            out.println("<tr><th>ID</th><th>Title</th><th>Author</th><th>Category</th><th>Availability</th></tr>");

	            while (rs.next()) {
	                out.println("<tr>");
	                out.println("<td>" + rs.getInt("bookid") + "</td>");
	                out.println("<td>" + rs.getString("title") + "</td>");
	                out.println("<td>" + rs.getString("author") + "</td>");
	                out.println("<td>" + rs.getString("category") + "</td>");
	                out.println("<td>" + rs.getString("availability") + "</td>");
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
