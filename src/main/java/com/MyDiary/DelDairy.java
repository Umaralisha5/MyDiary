package com.MyDiary;
import java.io.IOException;
import java.sql.Connection;
import java.io.PrintWriter;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.servlet.RequestDispatcher;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class DeleteEmp
 */
@WebServlet("/DelDairy")
public class DelDairy extends HttpServlet {
   Connection con=null;
   Statement st=null;
   private static final long serialVersionUID = 1L;
    public  DelDairy()
    {
       
        try
         {
	  Class.forName("com.mysql.cj.jdbc.Driver");  
	  con=DriverManager.getConnection("jdbc:mysql://localhost:3306/mydiary?allowPublicKeyRetrieval=true&useSSL=false","root","root");
	  st=con.createStatement();
           }
          catch(ClassNotFoundException e)
          {
    	System.out.println("driver not found");
           }
          catch(SQLException e)
           {	
    	System.out.println(e.getMessage());
           }
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
    {
         try
         {
        	 String date =request.getParameter("edate");
        	 ResultSet rs=st.executeQuery("select * from person where edate="+date);
        	 
        	 if(rs.next())
        	 {
        		 st.executeUpdate("delete from person where edate="+date);
        		 RequestDispatcher rd=request.getRequestDispatcher("Statuss.html");	
        		 rd.forward(request,response);
        	 }
        	 else
        	 {
        		 request.setAttribute("msg","Invalid Date. please Try Again");
        		 RequestDispatcher rd=request.getRequestDispatcher("DairyDel.jsp");
        		 rd.forward(request,response);
        	 }
         }
         catch(SQLException e)
         {
 			System.out.println(e.getMessage());
  }
    }

        	 }
        
