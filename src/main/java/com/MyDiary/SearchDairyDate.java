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
 * Servlet implementation class SearchEmp
 */
@WebServlet("/SearchDairyDate")
public class SearchDairyDate extends HttpServlet {
   Connection con=null;
   Statement st=null;
   private static final long serialVersionUID = 1L;
    public  SearchDairyDate()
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
        	 PrintWriter pw=response.getWriter();
        	 ResultSet rs=st.executeQuery("select * from person where edate="+date);
        	 
        	 if(rs.next())
        	 {
        		 request.setAttribute("date", rs.getString (1));
        		 request.setAttribute("Whappens", rs.getString (2));
        		 request.setAttribute("Good", rs.getString (3));
        		 request.setAttribute("Bad", rs.getString (4));
        		 RequestDispatcher rd=request.getRequestDispatcher("UpdateDairy.jsp");
        		 rd.forward(request,response);
        	 }
        	 else
        	 {
        		 request.setAttribute("msg","Invalid date. please Try Again");
        		 RequestDispatcher rd=request.getRequestDispatcher("SearchDate.jsp");
        		 rd.forward(request,response);
        	 }
         }
         catch(SQLException e)
         {
 			System.out.println(e.getMessage());
  }
    }

        	 }
        