<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
</head>
<body>
    <p>追加する学生の情報を入力してください。</p>
    <form action="add" method="post">
        <table>
            <tr>
            <td>学生番号</td>
            <td>：<input type="number" name="id"></td>
            </tr>
            <tr>
            <td>学生名</td>
            <td>：<input type="text" name="name"></td>
            </tr>
            <tr>
                <td>コース番号</td>
                <td>：
                    <select name="course_id">
                        <option value="1">1</option>
                        <option value="2">2</option>
                        <option value="3">3</option>
                    </select>
                </td>
            </tr>
        </table>
        <input type="submit" value="送信">
    </form>
    <a><a href="menu.jsp">メニューへ</a></p>
</body>
</html>