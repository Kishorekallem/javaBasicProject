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
 * Servlet implementation class BookReturnServlet
 */
@WebServlet("/BookReturnServlet")
public class BookReturnServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BookReturnServlet() {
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

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            final String URL ="jdbc:mysql://localhost:3306/library_db?user=root&password=123456";
            Connection conn = DriverManager.getConnection(URL);
            
            // Update issued_books status
            String updateIssued = "UPDATE issued_books SET status = 'Returned' WHERE studentid = ? AND bookid = ? AND status = 'Issued'";
            PreparedStatement ps1 = conn.prepareStatement(updateIssued);
            ps1.setString(1, studentid);
            ps1.setInt(2, bookid);
            ps1.executeUpdate();

            // Update books availability
            String updateBook = "UPDATE books SET availability = 'Available' WHERE bookid = ?";
            PreparedStatement ps2 = conn.prepareStatement(updateBook);
            ps2.setInt(1, bookid);
            ps2.executeUpdate();

            ps1.close();
            ps2.close();
            conn.close();

            response.getWriter().println("Book returned successfully!");
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
		
	}

}
