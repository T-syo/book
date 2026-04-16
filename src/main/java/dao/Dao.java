package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class Dao {
    public Connection getConnection() throws Exception {
        // H2 Database用の設定
        Class.forName("org.h2.Driver");
        // あなたのPCのDBパスに合わせてください
        String url = "jdbc:h2:C:/Users/T-syo/book";
        String user = "sa";
        String password = "";
        return DriverManager.getConnection(url, user, password);
    }
}