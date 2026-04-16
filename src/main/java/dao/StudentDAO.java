package dao;
 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.Student;
 
public class StudentDAO extends Dao {
 
    public List<Student> selectAll() throws Exception {
        List<Student> list = new ArrayList<>();
 
        Connection con = getConnection();
        PreparedStatement st = con.prepareStatement("SELECT * FROM STUDENT");
        ResultSet rs = st.executeQuery();
 
        while (rs.next()) {
            Student s = new Student();
            s.setId(rs.getInt("STUDENT_ID"));
            s.setName(rs.getString("STUDENT_NAME"));
            s.setCourseId(rs.getInt("COURSE_ID"));
            list.add(s);
        }
 
        st.close();
        con.close();
        return list;
    }
 
    public Student searchById(int id) throws Exception {
        Student s = null;
 
        Connection con = getConnection();
        PreparedStatement st = con.prepareStatement("SELECT * FROM STUDENT WHERE STUDENT_ID = ?");
        st.setInt(1, id);
        ResultSet rs = st.executeQuery();
 
        if (rs.next()) {
            s = new Student();
            s.setId(rs.getInt("STUDENT_ID"));
            s.setName(rs.getString("STUDENT_NAME"));
            s.setCourseId(rs.getInt("COURSE_ID"));
        }
 
        st.close();
        con.close();
        return s;
    }
 
    public int update(Student student) throws Exception {
        Connection con = getConnection();
 
        PreparedStatement st = con.prepareStatement(
            "UPDATE STUDENT SET STUDENT_NAME = ?, COURSE_ID = ? WHERE STUDENT_ID = ?"
        );
        st.setString(1, student.getName());
        st.setInt(2, student.getCourseId());
        st.setInt(3, student.getId());
 
        int line = st.executeUpdate();
 
        st.close();
        con.close();
        return line;
    }
    public int delete(int id) throws Exception {
        Connection con = getConnection();
        PreparedStatement st = con.prepareStatement(
            "DELETE FROM STUDENT WHERE STUDENT_ID = ?"
        );
        st.setInt(1, id);
        int line = st.executeUpdate();
        st.close();
        con.close();
        return line;
    }
    public int insertStudent(Student student) throws Exception {
        Connection con = getConnection();
        PreparedStatement st = con.prepareStatement(
            "INSERT INTO STUDENT (STUDENT_NAME, COURSE_ID) VALUES (?, ?)"
        );
        st.setString(1, student.getName());
        st.setInt(2, student.getCourseId());
 
        int line = st.executeUpdate();
 
        st.close();
        con.close();
        return line;
    }
    public int insert(Student student) throws Exception {
        Connection con = getConnection();
        PreparedStatement st = con.prepareStatement(
            "INSERT INTO STUDENT (STUDENT_ID, STUDENT_NAME, COURSE_ID) VALUES (?, ?, ?)"
        );
        st.setInt(1, student.getId());
        st.setString(2, student.getName());
        st.setInt(3, student.getCourseId());
        int line = st.executeUpdate();
        st.close();
        con.close();
        return line;
    } 
}