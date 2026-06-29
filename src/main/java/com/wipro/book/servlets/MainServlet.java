package com.wipro.book.servlets;

import java.io.IOException;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.bean.BookBean;
import com.wipro.book.dao.AuthorDAO;
import com.wipro.book.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/main")
public class MainServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String operation =(String) request.getParameter("operation");
		
		if(operation.equals("AddBooks")) {
			
			String result = addBook(request);
			
			if(result.equals("SUCCESS")) {
				response.sendRedirect("Menu.html");
			}
			else if(result.equals("FAIL")) {
				response.sendRedirect("Failure.html");
			}
			else {
				response.sendRedirect("invalid.html");
			}
		}
		else if(operation.equals("Search")) {
			
			BookBean bookBean = viewBook(request.getParameter("isbn"));
			
			if(bookBean == null) {
				response.sendRedirect("invalid.html");
			}
			else {
				request.setAttribute("bookBean",bookBean);
				
				RequestDispatcher rd = request.getRequestDispatcher("View.jsp");
				rd.forward(request, response);
			}
			
		}
		
	}
	
	public String addBook(HttpServletRequest request) {
		
		BookBean bookBean = new BookBean();
		
		String isbn = request.getParameter("isbn");
		bookBean.setIsbn(isbn);
		
		String bookName = request.getParameter("bookName");
		bookBean.setBookName(bookName);
		
		char bookType = request.getParameter("bookType").charAt(0);
		bookBean.setBookType(bookType);
		
		String authorName = request.getParameter("authorName");
		AuthorDAO authorDAO = new AuthorDAO();
		AuthorBean authorBean = authorDAO.getAuthor(authorName);
		bookBean.setAuthor(authorBean);
		
		String costStr = request.getParameter("bookCost");
		if(costStr == null || costStr.trim().equals("")) {
			return "INVALID";
		}
		float cost = Float.parseFloat(costStr);
		bookBean.setCost(cost);
		
		Administrator ad = new Administrator();
		String result = ad.addBook(bookBean);
		
		return result;
	}

	public BookBean viewBook(String isbn) {
		
		Administrator ad = new Administrator();
		
		return ad.viewBook(isbn); 
		
	}

}
