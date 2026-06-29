package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.util.DBUtil;

public class AuthorDAO {
	
	private static Connection con = null;
	
	public AuthorBean getAuthor(int authorCode) {
		
		try {
			con = DBUtil.getDBConnection();
			PreparedStatement ps = con.prepareStatement("SELECT * FROM AUTHOR_TBL WHERE AUTHOR_CODE = ?");
			
			ps.setInt(1, authorCode);
			
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				AuthorBean authorBean = new AuthorBean();
				
				authorBean.setAuthorCode(rs.getInt(1));
				authorBean.setAuthorName(rs.getString(2));
				authorBean.setContactNo(rs.getLong(3));
				
				return authorBean;
			}
			
;		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}
		return null;
	}

	
	public AuthorBean getAuthor(String authorName) {
		
		try {
			con = DBUtil.getDBConnection();
			PreparedStatement ps = con.prepareStatement("SELECT * FROM AUTHOR_TBL WHERE AUTHOR_NAME = ?");
			
			ps.setString(1, authorName);
			
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				AuthorBean authorBean = new AuthorBean();
				
				authorBean.setAuthorCode(rs.getInt(1));
				authorBean.setAuthorName(rs.getString(2));
				authorBean.setContactNo(rs.getLong(3));
				
				return authorBean;
			}
			
;		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}
		return null;
		
	}
	
}







