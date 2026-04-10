<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Products</title>
<link href='style.css' rel='stylesheet'>
</head>
<body>
<h2>Add Contact</h2>

<form action="${pageContext.request.contextPath}/contacts/add" method="post">
    ID:
    <input type="number" name="id" required />

    Name:
    <input type="text" name="name" required />

    Email:
    <input type="email" name="email" required />

    <button type="submit">Add Contact</button>
</form>

<hr/>
	<jsp:include page="menu.jsp" />
	<h3>Contacts</h3>
	<table border="1" class="mytab">
		<tr>
			<th>Id</th>
			<th>Name</th>
			<th>Email</th>
			<c:forEach items="${contacts}" var="c">
				<tr>
					<td>${c.id}</td>
					<td>${c.name}</td>
					<td>${c.email}</td>
				</tr>
			</c:forEach>
			<form action="" method="">
				<tr>
					<td><input type='text' name='id'></td>
					<td><input type='text' name='name'></td>
					<td><input type='text' name='price'></td>
				</tr>
				<tr>
					<th colspan='3'><button>Add</button>
				</tr>
			</form>
	</table>
</body>
</html>

