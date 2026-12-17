<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Welcome</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<div class="page">
    <h1>Welcome, <c:out value="${sessionScope.username}"/>!</h1>
    <div class="box">
        <p>Session ID: <c:out value="${pageContext.session.id}"/></p>
        <p>This page is protected. Without a session you are sent back to the login page.</p>
    </div>
    <a class="button" href="${pageContext.request.contextPath}/logout">Logout</a>
</div>
</body>
</html>
