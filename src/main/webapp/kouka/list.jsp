<%@page contentType="text/html; charset=UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>学生一覧</title></head>
<body>
    <h2>学生一覧</h2>
    <table border="1">
        <tr><th>学生番号</th><th>学生名</th><th>コース番号</th></tr>
        <%-- JSTLでの繰り返し処理 --%>
        <c:forEach var="stu" items="${list}">
            <tr>
                <td><c:out value="${stu.id}" /></td>
                <td><c:out value="${stu.name}" /></td>
                <td><c:out value="${stu.courseId}" /></td>
            </tr>
        </c:forEach>
    </table>
    <p><a href="menu.jsp">メニュー画面へ戻る</a></p>
</body>
</html>