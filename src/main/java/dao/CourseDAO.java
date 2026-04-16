package dao;
 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.Course;
 
public class CourseDAO extends Dao {
 
    public List<Course> selectAll() throws Exception {
        List<Course> list = new ArrayList<>();
 
        Connection con = getConnection();
        PreparedStatement st = con.prepareStatement("SELECT * FROM COURSE");
        ResultSet rs = st.executeQuery();
 
        while (rs.next()) {
            Course c = new Course();
            c.setId(rs.getInt("COURSE_ID"));
            c.setName(rs.getString("COURSE_NAME"));
            list.add(c);
        }
 
        st.close();
        con.close();
        return list;
    }
}