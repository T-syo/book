<%@page contentType="text/html; charset=UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<body>
    <h2>検索結果</h2>
    <table border="1">
        <tr><th>学生番号</th><th>学生名</th><th>コース番号</th></tr>
        <c:forEach var="stu" items="${list}">
            <tr>
                <td><c:out value="${stu.id}" /></td>
                <td><c:out value="${stu.name}" /></td>
                <td><c:out value="${stu.courseId}" /></td> [cite: 27]
            </tr>
        </c:forEach>
    </table>
    <p><a href="menu.jsp">メニューへ</a></p>
</body>
</html>