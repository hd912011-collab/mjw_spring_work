<%--
  Created by IntelliJ IDEA.
  User: it
  Date: 25. 10. 1.
  Time: 오후 3:22
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@include file="../includes/header.jsp"%>
    <div class="row content">
        <div class="col">
            <div class="card">
                <div class="card-head">
                    <h2>Todo 등록하기</h2>
                </div>
                <div class="card-body">
                    <form action="/todo/register" method="post">
                        <div class="input-group input-group-sm mb-3">
                            <span class="input-group-text">Title</span>
                            <input type="text" class="form-control" name="title" placeholder="Title">
                        </div>

                        <div class="mb-3">
                            <label for="exampleFormControlTextarea1" class="form-label">Example textarea</label>
                            <textarea class="form-control" name="content" id="exampleFormControlTextarea1" rows="3"></textarea>
                        </div>
                        <div class="input-group mb-3">
                            <span class="input-group-text">DueDate</span>
                            <input type="date" class="form-control" name="duedate">
                        </div>
                        <div class="input-group mb-3">
                            <span class="input-group-text">Writer</span>
                            <input type="text" class="form-control" name="writer" placeholder="Writer">
                        </div>

                        <div class="input-group input-group-lg">
                            <button type="submit" class="btn btn-primary">Register</button>
                            <button type="reset" class="btn btn-secondary">Reset</button>
                        </div>
                    </form>
                    <script>
                        const serverValidResult={}
<%--                        <c:forEach items="${errors}" var="error">--%>
<%--                        serverValidResult[`${error.getField()}`]=`${error.defaultMessage}`--%>
<%--                        </c:forEach>--%>
<%--                        console.log(serverValidResult)--%>
                        console.log(`${errors}`)
                    </script>
                </div>
            </div>
        </div>
    </div>
<%@include file="../includes/footer.jsp"%>
