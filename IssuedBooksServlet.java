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
 * Servlet implementation class IssuedBooksServlet
 */
@WebServlet("/IssuedBooksServlet")
public class IssuedBooksServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public IssuedBooksServlet() {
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
        out.println("<h2>Issued Books</h2>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            final String URL ="jdbc:mysql://localhost:3306/library_db?user=root&password=123456";
            Connection conn = DriverManager.getConnection(URL);
           
            String sql = "SELECT ib.issueid, b.bookid, b.title, b.author, b.category, " +
                         "s.studentid, CONCAT(s.firstname, ' ', s.lastname) AS studentname, " +
                         "ib.issuedate, ib.returndate, ib.status " +
                         "FROM issued_books ib " +
                         "JOIN books b ON ib.bookid = b.bookid " +
                         "JOIN student_users s ON ib.studentid = s.studentid " +
                         "WHERE ib.status = 'Issued' " +
                         "ORDER BY ib.issuedate DESC";

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            out.println("<table border='1'>");
            out.println("<tr><th>Issue ID</th><th>Title</th><th>Author</th><th>Category</th><th>Student</th><th>Issue Date</th><th>Return Date</th><th>Status</th></tr>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt("issueid") + "</td>");
                out.println("<td>" + rs.getString("title") + "</td>");
                out.println("<td>" + rs.getString("author") + "</td>");
                out.println("<td>" + rs.getString("category") + "</td>");
                out.println("<td>" + rs.getString("studentname") + "</td>");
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
        }
    }
		
	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
