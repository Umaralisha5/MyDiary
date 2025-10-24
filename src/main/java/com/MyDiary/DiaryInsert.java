package com.MyDiary;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DiaryInsert")
public class DiaryInsert extends HttpServlet {
   Connection con=null;
   Statement st=null;
   private static final long serialVersionUID = 1L;
    public  DiaryInsert()
    {
        super();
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
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
    {
         try
         {
        	 String date=request.getParameter("edate");
        	 String Whappens=request.getParameter("eWhappens");
        	 String Good=request.getParameter("egood");
        	 String Bad=request.getParameter("ebad");
        	 System.out.println(date+" "+Whappens+" "+Good+" "+Bad+" ");
        	 st.executeUpdate("insert into person values('"+date+"','"+Whappens+"','"+Good+"','"+Bad+"')");
        	 st.close();
        	 con.close();
         }
         catch(SQLException e)
         {
        			System.out.println(e.getMessage());
         }
         PrintWriter pw=response.getWriter();
         pw.print("Diary Recorded is inserted sucess.........");
    }}
