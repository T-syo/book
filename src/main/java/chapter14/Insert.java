package chapter14;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.naming.InitialContext;
import javax.sql.DataSource;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Page;

@WebServlet(urlPatterns={"/chapter14/insert"})
public class Insert extends HttpServlet {

    // GET → フォームを表示
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        PrintWriter out = response.getWriter();
        Page.header(out);

        out.println("<h2>商品追加フォーム</h2>");
        out.println("<form action=\"insert\" method=\"post\">");
        out.println("商品名：<input type=\"text\" name=\"name\"><br>");
        out.println("価格：<input type=\"text\" name=\"price\"><br>");
        out.println("<input type=\"submit\" value=\"追加\">");
        out.println("</form>");

        Page.footer(out);
    }

    // POST → DBに登録
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        PrintWriter out = response.getWriter();
        Page.header(out);

        try {
            // パラメータ取得
            String name = request.getParameter("name");
            String priceStr = request.getParameter("price");

            // nullチェック
            if (name == null || name.isEmpty() ||
                priceStr == null || priceStr.isEmpty()) {

                out.println("商品名または価格が入力されていません。");
                Page.footer(out);
                return;
            }

            int price = Integer.parseInt(priceStr);

            // DB接続
            InitialContext ic = new InitialContext();
            DataSource ds = (DataSource) ic.lookup("java:/comp/env/jdbc/book");
            Connection con = ds.getConnection();

            // SQL実行
            PreparedStatement st = con.prepareStatement(
                "insert into product(name, price) values(?, ?)"
            );
            st.setString(1, name);
            st.setInt(2, price);

            int line = st.executeUpdate();

            if (line > 0) {
                out.println("追加に成功しました。");
            }

            st.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace(out);
        }

        Page.footer(out);
    }
}