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
 * Servlet implementation class EditBookServlet
 */
@WebServlet("/EditBookServlet")
public class EditBookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public EditBookServlet() {
        super();
        // TODO Auto-generated constructor stub
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // update logic here
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int bookid = Integer.parseInt(request.getParameter("bookid"));
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            final String URL ="jdbc:mysql://localhost:3306/library_db?user=root&password=123456";
            Connection conn = DriverManager.getConnection(URL);
           
            String sql = "SELECT * FROM books WHERE bookid = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, bookid);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                out.println("<html><head><title>Edit Book</title></head><body>");
                out.println("<h2>Edit Book Details</h2>");
                out.println("<form action='UpdateBookServlet' method='post'>");
                out.println("<input type='hidden' name='bookid' value='" + bookid + "'>");
                out.println("Title: <input type='text' name='title' value='" + rs.getString("title") + "'><br><br>");
                out.println("Author: <input type='text' name='author' value='" + rs.getString("author") + "'><br><br>");
                out.println("Category: <input type='text' name='category' value='" + rs.getString("category") + "'><br><br>");
                out.println("<input type='submit' value='Update Book'>");
                out.println("</form>");
                out.println("</body></html>");
            } else {
                out.println("<p>Book not found.</p>");
            }

            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e) {
            out.println("<p>Error: " + e.getMessage() + "</p>");
        }
    }


	

}
