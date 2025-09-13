package com.adv_java;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

/**
 * Servlet implementation class BookIssueServlet
 */
@WebServlet("/BookIssueServlet")
public class BookIssueServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BookIssueServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		 String studentid = request.getParameter("studentid");
	        int bookid = Integer.parseInt(request.getParameter("bookid"));
	        String issuedate = request.getParameter("issuedate");
	        String returndate = request.getParameter("returndate");

	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            final String URL ="jdbc:mysql://localhost:3306/library_db?user=root&password=123456";
	            Connection conn = DriverManager.getConnection(URL);
	            
	            // Insert into issued_books
	            String sql = "INSERT INTO issued_books (studentid, bookid, issuedate, returndate, status) VALUES (?, ?, ?, ?, 'Issued')";
	            PreparedStatement ps = conn.prepareStatement(sql);
	            ps.setString(1, studentid);
	            ps.setInt(2, bookid);
	            ps.setString(3, issuedate);
	            ps.setString(4, returndate);
	            ps.executeUpdate();

	            // Update book availability
	            String updateSql = "UPDATE books SET availability = 'Issued' WHERE bookid = ?";
	            PreparedStatement ps2 = conn.prepareStatement(updateSql);
	            ps2.setInt(1, bookid);
	            ps2.executeUpdate();
	            
	            ps.close();
	            ps2.close();
	            conn.close();

	            response.getWriter().println("Book issued successfully!");
	        } catch (Exception e) {
	            e.printStackTrace();
	            response.getWriter().println("Error: " + e.getMessage());
	        }
		
	}

}
