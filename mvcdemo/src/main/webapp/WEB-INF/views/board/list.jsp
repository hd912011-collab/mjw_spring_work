<%--
  Created by IntelliJ IDEA.
  User: it
  Date: 25. 9. 30.
  Time: 오후 12:47
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<html>
<head>
    <title>Title</title>
</head>
<body>
<a href="/board/register">글등록</a>
<table border="1" width="80%">
    <tr>
        <th>번호</th>
        <th>제목</th>
        <th>작성자</th>
        <th>작성일</th>
        <th>조회수</th>
    </tr>
    <c:forEach items="${list}" var="board">
        <tr>
            <td>${board.num}</td>
            <td><a href="/board/view?num=${board.num}">${board.title}</a></td>
            <td>${board.id}</td>
            <td>${board.postdate}</td>
            <td>${board.visitcount}</td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
