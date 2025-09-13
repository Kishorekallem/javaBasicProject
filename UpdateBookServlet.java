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
 * Servlet implementation class UpdateBookServlet
 */
@WebServlet("/UpdateBookServlet")
public class UpdateBookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UpdateBookServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int bookid = Integer.parseInt(request.getParameter("bookid"));
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String category = request.getParameter("category");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            final String URL ="jdbc:mysql://localhost:3306/library_db?user=root&password=123456";
            Connection conn = DriverManager.getConnection(URL);
           
            String sql = "UPDATE books SET title = ?, author = ?, category = ? WHERE bookid = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, title);
            ps.setString(2, author);
            ps.setString(3, category);
            ps.setInt(4, bookid);
            ps.executeUpdate();

            ps.close();
            conn.close();

            response.sendRedirect("AdminBookManagerServlet"); // Refresh book list
        } catch (Exception e) {
            response.getWriter().println("Error: " + e.getMessage());
        }
    }

}
