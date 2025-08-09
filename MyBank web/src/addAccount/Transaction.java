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
 * Servlet implementation class Transaction
 */
public class Transaction extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Transaction() {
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
			
            int DaccNo = Integer.parseInt(request.getParameter("DaccNo"));
            int WaccNo = Integer.parseInt(request.getParameter("WaccNo"));
            Double trans = Double.parseDouble(request.getParameter("trans"));
            
            if(trans>0)
            {
            	Connection con = ConnectDB.getConnect();
            	
				PreparedStatement s1 = con.prepareStatement("select * from accountdetails where accNo=?");
				s1.setInt(1,DaccNo);
				ResultSet rs1 = s1.executeQuery();
				
				if(rs1.next())
				{
					
					Double balance = rs1.getDouble("balance");
					if(balance>=trans)
					{
						balance = balance - trans;
						PreparedStatement s2 = con.prepareStatement("update accountdetails set balance=? where accNo=?");
						s2.setDouble(1, balance);
						s2.setInt(2, DaccNo);
					    s2.executeUpdate();
						
						PreparedStatement r1 = con.prepareStatement("select * from accountdetails where accNo=?");
						r1.setInt(1,WaccNo);
						ResultSet rs2 = r1.executeQuery();
						
						if(rs2.next())
						{
							
							balance = rs2.getDouble("balance") + trans;
							PreparedStatement ps2 = con.prepareStatement("update accountdetails set balance=? where accNo=?");
							ps2.setDouble(1, balance);
							ps2.setInt(2, WaccNo);
							int i = ps2.executeUpdate();
							if(i>0)
							{
								System.out.println("Money Transfer Succesfully....");
								response.sendRedirect("dashboard.html");
							}
							else
							{
								System.err.println("Failed to Transfer Money...!!");
								response.sendRedirect("error.html");
							}
						}
						else{
							System.err.println("Receiver is Not Found..!");
							response.sendRedirect("error.html");
						}
					}
					else{
						System.err.println("Balance is Not Sufficient");
						response.sendRedirect("error.html");
					}
				}
				else{
					System.err.println("Senders Account is Not Found");
					response.sendRedirect("error.html");
				}
            }
            else{
            	System.err.println("Negative Amount is Not Allowed..!");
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

