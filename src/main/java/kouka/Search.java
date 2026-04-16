package kouka;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import bean.Student;
import dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns={"/kouka/search"})
public class Search extends HttpServlet {
	// 画面を表示
    public void doPost (
        HttpServletRequest request, HttpServletResponse response
    ) throws ServletException, IOException {
        try {
        	// 入力された名前を受け取る
            String name = request.getParameter("name");
            // データベースに接続
            StudentDAO dao = new StudentDAO();
            // 学生データを取得
            List<Student> allList = dao.selectAll();
            List<Student> resultList = new ArrayList<>();
            // 全データを1つずつ確認
            for (Student s : allList) {
                if (s.getName().contains(name)) {
                	// リストに追加
                    resultList.add(s);
                }
            }
            request.setAttribute("list", resultList);
            // searchreに移動
            request.getRequestDispatcher("/kouka/searchre.jsp")
            .forward(request, response);
        } catch (Exception e) {
        }
    }
}