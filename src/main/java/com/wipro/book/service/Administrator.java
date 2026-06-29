package com.wipro.book.service;

import com.wipro.book.bean.BookBean;
import com.wipro.book.dao.BookDAO;

public class Administrator {

	BookDAO bookDAO = new BookDAO();

	public String addBook(BookBean bookBean) {

		if ((bookBean == null || bookBean.getBookName() == null || bookBean.getBookName().trim().equals(""))
				|| bookBean.getIsbn() == null || bookBean.getIsbn().trim().equals("") || bookBean.getBookType() == ' '
				|| (bookBean.getBookType() != 'T' && bookBean.getBookType() != 'G') || bookBean.getCost() == 0
				|| bookBean.getAuthor() == null || bookBean.getAuthor().getAuthorName() == null
				|| bookBean.getAuthor().getAuthorName().trim().equals("")) {
			return "INVALID";
		}

		int result = bookDAO.createBook(bookBean);

		if (result == 1) {
			return "SUCCESS";
		} else {
			return "FAIL";
		}
	}

	public BookBean viewBook(String isbn) {

		if (isbn == null || isbn.equals(" ") || isbn.trim().isEmpty()) {
			return null;
		}

		return bookDAO.fetchBook(isbn);

	}

}
