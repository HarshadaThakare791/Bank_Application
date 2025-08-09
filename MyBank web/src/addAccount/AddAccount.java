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
 * Servlet implementation class AddAccount
 */
public class AddAccount extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AddAccount() {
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
		

		try{
			
			int accNo = Integer.parseInt(request.getParameter("accNo"));
			String name =(request.getParameter("name"));
			Double balance = Double.parseDouble(request.getParameter("balance"));
			Connection con = ConnectDB.getConnect(); 
			
			
			PreparedStatement ps = con.prepareStatement("select * from accountdetails where accNo=?");
			ps.setInt(1, accNo);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next())
			{
				System.out.println("Account Number Already Present in System..!!");
				response.sendRedirect("error.html");
			}
			else
			{
				if(balance > 0)
				{
					PreparedStatement ps1 = con.prepareStatement("insert into accountdetails values(?,?,?)");
					ps1.setInt(1, accNo);
					ps1.setString(2, name);
					ps1.setDouble(3, balance);
					
					int i = ps1.executeUpdate();
					
						if(i>0){
							System.out.println(i+"Record inserted....");
							response.sendRedirect("dashboard.html");
						}
						else{
							System.out.println("Failed to insert..!!");
							response.sendRedirect("error.html");
						}
					
					}
					else{
						System.out.println("Negative balance is not allowed....");
						response.sendRedirect("error.html");
					}
				}
			
		}
		catch(Exception e){
			e.printStackTrace();
		}
	
	}
		

}
