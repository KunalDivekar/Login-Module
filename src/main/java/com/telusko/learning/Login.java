package com.telusko.learning;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.telusko.dao.LoginDao;


@WebServlet("/Login")
public class Login extends HttpServlet {
	
       
       protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
    	   
    	       String uname = request.getParameter("uname"); //Fetch data from login.jsp
    	       String pass = request.getParameter("pass");
    	       
    	       LoginDao dao = new LoginDao();
    	       
    	       if(dao.check(uname,pass))
    	       {   
    	    	   HttpSession session = request.getSession(); 
    	    	   session.setAttribute("username",uname); //assign the data
    	    	   response.sendRedirect("welcome.jsp"); //Go to welcome.jsp
    	       }
    	       else
    	       {
    	    	   response.sendRedirect("login.jsp"); //if username and password wrong then again redirect to login page
    	       }
    	       
	}

	
	}


