<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.wipro.book.bean.BookBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
	BookBean bookBean = (BookBean) request.getAttribute("bookBean");
	
	if(bookBean != null){
	%>

	<table border="1">
		<tr>
			<th>Title</th>
			<th>AuthorName</th>
		</tr>
		<tr>
			<td> <%= bookBean.getBookName() %> </td>
			<td> <%= bookBean.getAuthor().getAuthorName() %> </td>
		</tr>
		</table>
		<%
	}
		%>
</body>
</html>