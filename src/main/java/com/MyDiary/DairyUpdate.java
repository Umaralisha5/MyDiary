package com.MyDiary;

import java.io.IOException;
import java.sql.Connection;
import java.io.PrintWriter;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.servlet.RequestDispatcher;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
/**
 * Servlet implementation class UpdateEmp
 */
@WebServlet("/DairyUpdate")
public class DairyUpdate extends HttpServlet {
	
	 Connection con=null;
	   Statement st=null;
	   PreparedStatement pst=null;
	   private static final long serialVersionUID = 1L;
	    public  DairyUpdate()
	    {
	       
	        try
	         {
		  Class.forName("com.mysql.cj.jdbc.Driver");  
		  con=DriverManager.getConnection("jdbc:mysql://localhost:3306/mydiary?llowPublicKeyRetrieval=true&useSSL=false","root","root");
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
       
    /**
     * @see HttpServlet#HttpServlet()
     */
   
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		 try
         {
        	 String date =request.getParameter("edate");
        	 PrintWriter pw=response.getWriter();
        	 ResultSet rs=st.executeQuery("select * from person where edate="+date);
        	 if(rs.next()) {
        		 //   int eid = Integer.parseInt(request.getParameter("eid"));
        		    String Whappens = request.getParameter("eWhappens");
        		    String Good =request.getParameter("egood");
        		    String Bad =request.getParameter("ebad");
        		    System.out.println(date + " " + Whappens + " " + Good +" "+Bad);
        		    
        		    pst = con.prepareStatement("update person set eWhappens=?,egood=? ,ebad=? where edate=?");
        		    pst.setString(1, Whappens);
        		    pst.setString(2, Good);
        		    pst.setString(3, Bad);
        		    pst.setString(4, date);
        		    pst.executeUpdate();
        		    //con.commit();
        		    
        		    request.setAttribute("msg", "Record Updated suc....");
        		    RequestDispatcher rd = request.getRequestDispatcher("Diarywelpage.html");
        		    rd.forward(request,response);
        	 }
        		    
        	 }
        		    catch(SQLException e)
                {
         			System.out.println(e.getMessage());
          }
          

	}}
