package Repository;

import com.example.studentManagementA.Student;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.HashMap;

public class StudentRepository {
    HashMap<Integer, Student> studentDb=new HashMap<>();
    public String  getWelcome(){
        return "Welcome";
    }
    public Student getStudentById(@RequestParam("id") int id){
        if(!studentDb.containsKey(id)){
            return null;
        }
        return studentDb.get(id);
    }
    public String addStudent(@RequestBody Student student){
        if(studentDb.containsKey(student.getId())){
            return "Student already added";
        }
        studentDb.put(student.getId(),student);
        return "student added successfully";
    }
}
