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
 * Servlet implementation class ViewIssuedBooksServlet
 */
@WebServlet("/ViewIssuedBooksServlet")
public class ViewIssuedBooksServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ViewIssuedBooksServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		 String studentid = request.getParameter("studentid");
	        response.setContentType("text/html");
	        PrintWriter out = response.getWriter();

	        out.println("<html><head><title>Issued Books</title>");
	        out.println("<style>");
	        out.println("body { font-family: Arial; background: #f0f0f0; padding: 20px; }");
	        out.println("table { width: 80%; margin: auto; border-collapse: collapse; }");
	        out.println("th, td { padding: 12px; border: 1px solid #ccc; text-align: left; }");
	        out.println("th { background-color: #2196F3; color: white; }");
	        out.println("</style></head><body>");
	        out.println("<h2 style='text-align:center;'>Books Issued to " + studentid + "</h2>");

	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            final String URL ="jdbc:mysql://localhost:3306/library_db?user=root&password=123456";
	            Connection conn = DriverManager.getConnection(URL);
	            
	            String sql = "SELECT ib.issueid, ib.bookid, b.title, b.author, b.category, ib.issuedate, ib.returndate, ib.status " +
                        "FROM issued_books ib JOIN books b ON ib.bookid = b.bookid " +
                        "WHERE ib.studentid = ? AND ib.status = 'Issued'";
           PreparedStatement ps = conn.prepareStatement(sql);
           ps.setString(1, studentid);
           ResultSet rs = ps.executeQuery();

           out.println("<table>");
           out.println("<tr><th>Issue ID</th><th>Book ID</th><th>Title</th><th>Author</th><th>Category</th><th>Issue Date</th><th>Return Date</th><th>Status</th></tr>");

           while (rs.next()) {
               out.println("<tr>");
               out.println("<td>" + rs.getInt("issueid") + "</td>");
               out.println("<td>" + rs.getInt("bookid") + "</td>");
               out.println("<td>" + rs.getString("title") + "</td>");
               out.println("<td>" + rs.getString("author") + "</td>");
               out.println("<td>" + rs.getString("category") + "</td>");
               out.println("<td>" + rs.getDate("issuedate") + "</td>");
               out.println("<td>" + rs.getDate("returndate") + "</td>");
               out.println("<td>" + rs.getString("status") + "</td>");
               out.println("</tr>");
           }

           out.println("</table>");
	            rs.close();
	            ps.close();
	            conn.close();
	        } catch (Exception e) {
	            out.println("<p>Error: " + e.getMessage() + "</p>");
	            e.printStackTrace();
	        }

	        out.println("</body></html>");
		
	}

}
