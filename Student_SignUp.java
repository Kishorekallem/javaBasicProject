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
 * Servlet implementation class Student_SignUp
 */
@WebServlet("/StudentSignupServlet")
public class Student_SignUp extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Student_SignUp() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
		
		 String studentid = request.getParameter("studentid");
	        String firstname = request.getParameter("firstname");
	        String lastname = request.getParameter("lastname");
	        String email = request.getParameter("email");
	        String mobile = request.getParameter("mobile");
	        String password = request.getParameter("password");

	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            
	            final String URL ="jdbc:mysql://localhost:3306/library_db?user=root&password=123456";
	            Connection conn = DriverManager.getConnection(URL);
	            
	            String sql = "INSERT INTO student_users (studentid, firstname, lastname, email, mobile, password) VALUES (?, ?, ?, ?, ?, ?)";
	            PreparedStatement ps = conn.prepareStatement(sql);
	            ps.setString(1, studentid);
	            ps.setString(2, firstname);
	            ps.setString(3, lastname);
	            ps.setString(4, email);
	            ps.setString(5, mobile);
	            ps.setString(6, password);

	            int rows = ps.executeUpdate();
	            if (rows > 0) {
	                response.sendRedirect("Student_login.html");
	            } else {
	            	response.getWriter().println("Sign-up failed. Please try again.");
	            }

	            ps.close();
	            conn.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	            response.getWriter().println("Error: " + e.getMessage());
	        }
	            
		
	}

}
