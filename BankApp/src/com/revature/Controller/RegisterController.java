package com.revature.Controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.revature.DAO.BankDAO;

/**
 * Servlet implementation class RegisterController
 */
@WebServlet("/RegisterController")
public class RegisterController extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public RegisterController() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		PrintWriter out =response.getWriter();
		out.println("this is my controller page");
		
		String ID = request.getParameter("ID");
		String fname = request.getParameter("fname");
		String lname = request.getParameter("lname");
		long mob = Long.parseLong(request.getParameter("mob"));
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String address = request.getParameter("address");
		float balance = Float.parseFloat(request.getParameter("balance"));
		
		BankDAO dao = new BankDAO();
		System.out.println("Before Calling registerUser method ...");
		dao.registerUser(ID,fname,lname,mob,email,password,address,balance);
		System.out.println("After Calling registerUser method ...");
	
		response.sendRedirect("Success.jsp");
		
		
		
		
	}

}
