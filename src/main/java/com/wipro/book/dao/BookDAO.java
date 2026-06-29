package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.bean.BookBean;
import com.wipro.book.util.DBUtil;

public class BookDAO {
	
	private static Connection con = null;
	
	public BookBean fetchBook(String isbn) {
		
		try {
			
			con = DBUtil.getDBConnection();
			PreparedStatement ps1 = con.prepareStatement("SELECT * FROM BOOK_TBL WHERE ISBN = ?");
			
			ps1.setString(1, isbn);
			
			ResultSet rs1 = ps1.executeQuery();
			
			if(rs1.next()) {
				int authorCode = rs1.getInt("AUTHOR_CODE"); 
				
				PreparedStatement ps2 = con.prepareStatement("SELECT * FROM AUTHOR_TBL WHERE AUTHOR_CODE = ?");
				
				ps2.setInt(1, authorCode);
				
				ResultSet rs2 = ps2.executeQuery();
				
				AuthorBean authorBean = new AuthorBean();				
				if(rs2.next()) {
					
					authorBean.setAuthorCode(rs2.getInt(1));
					authorBean.setAuthorName(rs2.getString(2));
					authorBean.setContactNo(rs2.getLong(3));
					
				}
				BookBean bookBean = new BookBean();
				
				bookBean.setIsbn(rs1.getString("ISBN"));
				bookBean.setBookName(rs1.getString("BOOK_TITLE"));
				bookBean.setAuthor(authorBean);
				bookBean.setBookType(rs1.getString("BOOK_TYPE").charAt(0));
				bookBean.setCost(rs1.getDouble("BOOK_COST"));
				
				return bookBean;
			}
			
		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}
		
		return null;
	}
	
	public int createBook(BookBean bookBean) {
		
		try {
			
			con = DBUtil.getDBConnection();
			PreparedStatement ps = con.prepareStatement("INSERT INTO BOOK_TBL VALUES(?,?,?,?,?)");
			
			ps.setString(1, bookBean.getIsbn());
			ps.setString(2, bookBean.getBookName());
			ps.setString(3, Character.toString(bookBean.getBookType()));
			ps.setInt(4, bookBean.getAuthor().getAuthorCode());
			ps.setDouble(5, bookBean.getCost());
			
			int res = ps.executeUpdate();
			
			if(res >= 1) {
				return 1;
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
			return 0;
		}
		return 0;
	}

}












