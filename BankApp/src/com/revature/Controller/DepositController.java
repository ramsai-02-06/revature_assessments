package com.revature.Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.revature.DAO.BankDAO;

/**
 * Servlet implementation class DepositController
 */
@WebServlet("/DepositController")
public class DepositController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		request.getRequestDispatcher("deposit.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("ID") == null) {
            response.sendRedirect("Sign-in.jsp");
            return;
        }

        int userId = (int) session.getAttribute("ID");
        double amount = Double.parseDouble(request.getParameter("amount"));

        BankDAO dao = new BankDAO();
        boolean success = dao.depositAmount(ID, amount);

        if (success) {
            //response.sendRedirect("BalanceServlet");
        	 response.sendRedirect(request.getContextPath() + "/Transcation.jsp");
        } else {
            response.sendRedirect("Deposit.jsp?error=failed");
        }
	}

	}


