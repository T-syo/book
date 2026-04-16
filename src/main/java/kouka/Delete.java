package kouka;

import java.io.IOException;

import dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns={"/kouka/delete"})
public class Delete extends HttpServlet {
    public void doPost (HttpServletRequest request, HttpServletResponse response) 
        throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id")); // ID取得 [cite: 18]
            StudentDAO dao = new StudentDAO();
            dao.delete(id); // 実際に削除 [cite: 19]

            request.getRequestDispatcher("/kouka/deletere.jsp").forward(request, response);
        } catch (Exception e) { e.printStackTrace(); }
    }
}