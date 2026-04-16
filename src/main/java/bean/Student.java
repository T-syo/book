package bean;
 
/**
* 学生情報を保持するBeanクラス
* java.io.Serializable を実装します
*/
public class Student implements java.io.Serializable {
 
    private int id;         
    private String name;  
    private int courseId;   
 
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getCourseId() {
        return courseId;
    }
 
    public void setId(int id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }
}