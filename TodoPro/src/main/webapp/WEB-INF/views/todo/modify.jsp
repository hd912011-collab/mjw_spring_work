<%--
  Created by IntelliJ IDEA.
  User: it
  Date: 25. 10. 1.
  Time: 오후 3:22
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@include file="../includes/header.jsp"%>

    <div class="row content">
        <div class="col">
            <div class="card">
                <div class="card-head">
                    <h2>Todo 수정하기</h2>
                </div>
                <div class="card-body">
                    <form method="post" action="/todo/modify">
                    <div class="input-group input-group-sm mb-3">
                        <span class="input-group-text">Tno</span>
                        <input type="text" class="form-control" name="tno" value="${todo.tno}" readonly>
                    </div>
                    <div class="input-group input-group-sm mb-3">
                        <span class="input-group-text">Title</span>
                        <input type="text" class="form-control" name="title" value="${todo.title}">
                    </div>

                    <div class="mb-3">
                        <label for="exampleFormControlTextarea1" class="form-label">Content</label>
                        <textarea class="form-control" name="content" id="exampleFormControlTextarea1" rows="3">
                            ${todo.content}
                        </textarea>
                    </div>
                    <div class="input-group mb-3">
                        <span class="input-group-text">DueDate</span>
                        <input type="date" class="form-control" name="duedate" value="${todo.duedate}">
                    </div>
                    <div class="input-group mb-3">
                        <span class="input-group-text">Writer</span>
                        <input type="text" class="form-control" name="writer" value="${todo.writer}">
                    </div>
                    <div class="input-group mb-3">
                        <span class="input-group-text">Finished &nbsp;&nbsp;</span>
                        <input class="form-check-input" type="checkbox" name="finished" value="${todo.finished}"
                               ${todo.finished?"checked":" "}>
                    </div>

                    <div class="input-group input-group-lg mb-3">
                        <button type="submit" class="btn btn-primary">Modify</button>
                        <button type="button" class="btn btn-secondary">List</button>
                    </div>
                    </form>
                    <script>
                        document.querySelector(".btn-secondary").addEventListener("click",function (e){
                            self.location=`/todo/list?${pageRequestDTO.link}`;
                        },false);
                    </script>
                </div>
            </div>
        </div>
    </div>
<%@include file="../includes/footer.jsp"%>
