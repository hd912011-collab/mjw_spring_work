<%--
  Created by IntelliJ IDEA.
  User: it
  Date: 25. 9. 30.
  Time: 오후 3:59
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<table>
    <tr>
        <td>번호</td>
        <td>${boardDTO.num}</td>
    </tr>
    <tr>
        <td>제목</td>
        <td>${boardDTO.title}</td>
    </tr>
    <tr>
        <td>내용</td>
        <td>${boardDTO.content}</td>

    </tr>
    <tr>
        <td>아이디</td>
        <td>${boardDTO.id}</td>
    </tr>
    <tr>
        <td>등록일</td>
        <td>${boardDTO.postdate}</td>
    </tr>
    <tr>
        <td>조회수</td>
        <td>${boardDTO.visitcount}</td>
    </tr>
    <tr>
        <td colspan="2">
            <button type="button" onclick="location.href='/board/modify?num=${boardDTO.num}'">
                수정
            </button>
        </td>
    </tr>
    <tr>
        <td colspan="2">
            <button type="button" onclick="location.href='/board/remove?num=${boardDTO.num}'">
                삭제
            </button>
        </td>
    </tr>
    <tr>
        <td colspan="2">
            <button type="button" onclick="location.href='/board/list'">
                목록보기
            </button>
        </td>
    </tr>
</table>
</body>
</html>
