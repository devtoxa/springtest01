<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title></title>
</head>
<body>
	<h1>전체보기(${count})</h1>
	<form action="person_list">
		<select name="field">
			<option value="name">이름</option>
			<option value="job">직업</option>
		</select> <input type="text" name="word" /> <input type="submit" value="검색" />
	</form>
	<c:forEach items="${persons }" var="person">
	이름 : ${person.name } <br>
	아이디 :<a href="person_view?id=${person.id }">${person.id }</a>
		<br />
	성별 : ${person.gender } <br>
	직업 : ${person.job } <br>
		<br>
	</c:forEach>


</body>
</html>