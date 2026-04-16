<%@page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
</head>
<body>
    <p>削除する学生の番号を入力してください。</p>
    <form action="delete" method="post">
        学生番号 ： <input type="number" name="id"><br>
        <input type="submit" value="送信">
    </form>
    <p><a href="menu.jsp">メニューへ</a></p>
</body>
</html>