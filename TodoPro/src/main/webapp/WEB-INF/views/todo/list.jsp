<%--
  Created by IntelliJ IDEA.
  User: it
  Date: 25. 10. 1.
  Time: 오후 2:02
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@include file="../includes/header.jsp"%>


    <div class="row content">
        <div class="col">
            <div class="card">
                <div class="card-head">
                    <h2>게시판 리스트</h2>
                </div>
                <div class="card-body">
                    <div class="mb-3 mt-3"><h2>Search</h2></div>
                    <form action="/todo/list" method="get">
                        <input type="hidden" name="size" value="${pageRequestDTO.size}">
<%--                        <input type="hidden" name="page" value="${pageRequestDTO.page}">--%>
                        <div class="mb-3">
                            <input type="checkbox" name="finished" ${pageRequestDTO.finished?"checked":""}>완료여부
                        </div>
                        <div class="mb-3">
                            <input type="checkbox" name="types" value="t" ${pageRequestDTO.checkType("t")?"checked":""}>제목
                            <input type="checkbox" name="types" value="w" ${pageRequestDTO.checkType("w")?"checked":""}>작성자
                            <input type="checkbox" name="types" value="c" ${pageRequestDTO.checkType("c")?"checked":""}>내용
                            <input type="text" name="keyword" class="form-control" value="${pageRequestDTO.keyword}">
                        </div>
                        <div class="input-group mb-3 dueDateDiv">
                            <input type="date" name="from" class="from-control" value="${pageRequestDTO.from}">
                            <input type="date" name="to" class="from-control" value="${pageRequestDTO.to}">
                        </div>
                        <div class="input-group mb-3">
                            <button type="submit" class="btn btn-primary">Search</button>
                            <button type="reset" class="btn btn-secondary">Clear</button>
                        </div>
                    </form>
                    <div class="mb-3 mt-3"><h2>목록보기</h2></div>
                    <table class="table">
                        <thead>
                        <tr>
                            <th scope="col">번호</th>
                            <th scope="col">제목</th>
                            <th scope="col">작성자</th>
                            <th scope="col">DueDate</th>
                            <th scope="col">Finished</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach items="${responseDTO.dtoList}" var="todo">
                            <tr>
                                <td>${todo.tno}</td>
                                <td><a href="/todo/view?tno=${todo.tno}&${pageRequestDTO.link}">${todo.title}</a></td>
                                <td>${todo.writer}</td>
                                <td>${todo.duedate}</td>
                                <td>${todo.finished}</td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                    <nav aria-label="...">
                        <ul class="pagination">
                            <c:if test="${responseDTO.prev}">
                                <li class="page-item"><a href="#" class="page-link" data-num="${responseDTO.start-1}">Previous</a></li>
                            </c:if>
                            <c:forEach begin="${responseDTO.start}" end="${responseDTO.end}" var="num">
                                <li class="page-item ${responseDTO.page==num?"active":""}">
                                    <a class="page-link" href="#" data-num="${num}">${num}</a></li>
                            </c:forEach>
                            <c:if test="${responseDTO.next}">
                                <li class="page-item"><a class="page-link" href="#" data-num="${responseDTO.end+1}">Next</a></li>
                            </c:if>
                        </ul>
                    </nav>
                    <script>
                        document.querySelector(".pagination").addEventListener("click",function (e){
                            e.preventDefault();
                            e.stopPropagation();

                            const target=e.target;
                            if(target.tagName!=='A'){
                                return
                            }
                            const num=target.getAttribute("data-num")
                            const formObj=document.querySelector("form")
                            formObj.innerHTML+=`<input type='hidden' name='page' value='\${num}'>`
                            formObj.submit();
                        }, false)
                        document.querySelector(".btn-secondary").addEventListener("click",function (e){
                            e.preventDefault()
                            e.stopPropagation()
                            self.location='/todo/list'
                        }, false)

                    </script>
                </div>
            </div>
        </div>
    </div>
</div>
<%@include file="../includes/footer.jsp"%>
