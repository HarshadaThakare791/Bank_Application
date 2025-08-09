<%@page import="java.sql.*"%>
<%@page import="myBankDB.ConnectDB" %>
<%@page import= "java.util.*" %>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
<link rel="stylesheet" type="text/css" href="Css/viewSpecific.css">
</head>
<body>
       <form action="viewSpecific.jsp">
       <input type=text name="accNo" placeholder="Enter a Account no">
       <input type="submit" name="View"> 
       
       <%
       try{
    	   String accNo = request.getParameter("accNo");
    	   if(accNo!=null)
    	  {
    		   %>
    		   <table>
    <tr>
       <th>Account no</th>
       <th>Account Holder's name</th>
       <th>Balance</th>
       </tr>
       
       <% 
       
        Connection con = ConnectDB.getConnect(); 
		PreparedStatement ps = con.prepareStatement("select * from accountdetails where accNo=?");
		ps.setInt(1, Integer.parseInt(accNo));
		ResultSet rs = ps.executeQuery();
		
		while(rs.next())
		{
	  %>
			<tr>
			  <td><%=rs.getInt(1)%></td>
			  <td><%=rs.getString(2)%></td>
			  <td><%=rs.getString(3)%></td>
			  
        <% 
    	   }
       }
      }
       catch(Exception e){
    	   e.printStackTrace();
       }
      
       %>
       </table>
       
       </form>
</body>
</html>