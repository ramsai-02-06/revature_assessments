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
 * Servlet implementation class LoginController
 */
@WebServlet("/LoginController")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		PrintWriter out =response.getWriter();
		out.println("this is my controller page");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		BankDAO dao = new BankDAO();
		boolean Result = dao.LoginUser(email,password);
		out.println("login is success");
		
		if(Result)
		{
			response.sendRedirect("Transcation.jsp");
		}
		else
		{
		out.println("Something Went Wrong Recheck the email and Password ");
		response.sendRedirect("Sign-in.jsp");
	}

		
	}
}
