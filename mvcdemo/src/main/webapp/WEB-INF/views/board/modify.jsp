<%--
  Created by IntelliJ IDEA.
  User: it
  Date: 25. 9. 30.
  Time: 오후 4:25
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="/board/modify" method="post">
    <input type="hidden" name="num" value="${boardDTO.num}">
    <table>
        <tr>
            <td>제목</td>
            <td><input type="text" name="title" value="${boardDTO.title}"></td>
        </tr>
        <tr>
            <td>내용</td>
            <td><textarea name="content" cols="30" rows="5">${boardDTO.content}</textarea></td>
        </tr>
        <tr>
            <td>id</td>
            <td><input type="text" name="id" value="${boardDTO.id}" readonly></td>
        </tr>
        <tr>
            <td colspan="2"><input type="submit" value="글수정"></td>
        </tr>
    </table>
</form>
</body>
</html>
