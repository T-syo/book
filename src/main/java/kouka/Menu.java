package kouka;
 
import java.io.IOException;
import java.util.List;

import bean.Student;
import dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
 
@WebServlet(urlPatterns={"/kouka/menu"})

public class Menu extends HttpServlet {

	// 画面を表示

    public void doGet (

        HttpServletRequest request, HttpServletResponse response

    ) throws ServletException, IOException {

        try {

        	// データベースに接続

            StudentDAO dao = new StudentDAO();

            // 学生データを取得

            List<Student> list = dao.selectAll(); 

            request.setAttribute("list", list);

            // listへ移動

            request.getRequestDispatcher("/kouka/list.jsp")

            .forward(request, response);

        } catch (Exception e) {

        }

    }

}
 