package addAccount;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import myBankDB.ConnectDB;

/**
 * Servlet implementation class Deposite
 */
public class Deposite extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Deposite() {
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
		
		try
		{
			
			int accNo = Integer.parseInt(request.getParameter("accNo"));
			Double damt = Double.parseDouble(request.getParameter("damt"));
			
			if(damt > 0)
			{
				Connection con = ConnectDB.getConnect();
				PreparedStatement ps1 = con.prepareStatement("select * from accountdetails where accNo=?");
				ps1.setInt(1,accNo);
				ResultSet rs1 = ps1.executeQuery();
				if(rs1.next())
				{
					
					double	balance = rs1.getDouble(3)+damt;
					PreparedStatement ps2 = con.prepareStatement("update accountdetails set balance=? where accNo=?");
					ps2.setDouble(1, balance);
					ps2.setInt(2, accNo);
					
					int i = ps2.executeUpdate();
					if(i>0)
					{
						System.out.println("Deposited Succesfully....");
						response.sendRedirect("dashboard.html");
					}
					else
					{
						System.out.println("Failed to deposit...!!");
						response.sendRedirect("error.html");

					}
				}
				else
				{
					System.err.println("Account not found...!!!");	
					response.sendRedirect("error.html");
				}
			}
			else
			{
				System.err.println("Negative Value Not Allowed...!!!");
				response.sendRedirect("error.html");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
			response.sendRedirect("error.html");
		}
	
	}

}
