<%--
  Created by IntelliJ IDEA.
  User: it
  Date: 25. 9. 30.
  Time: 오전 10:07
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="/todo/register" method="post">
    name : <input type = "text" name = "name"><br>
    age : <input type = "text" name = "age"><br>
    gender : <input type="radio" name = "gender" value="남자" checked>
            <input type="radio" name = "gender" value="여자"><br>
    <input type="submit" value="전송">
</form>
</body>
</html>
