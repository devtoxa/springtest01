<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>상세보기</h1>
	이름 : ${person.name }
	<br> 아이디 :${person.id }
	<br> 성별 : ${person.gender }
	<br> 성별 : ${person.job }
	<br>
	<button type="button"
		onclick="location.href='person_delete?id=${person.id}'">삭제</button>
	<button type="button"
		onclick="location.href='person_update?id=${person.id}'">수정화면으로</button>
</body>
</html>