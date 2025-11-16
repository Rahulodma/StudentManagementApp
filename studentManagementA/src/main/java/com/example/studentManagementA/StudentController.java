package com.example.studentManagementA;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@RequestMapping("/api/v1")
public class StudentController {
    @Autowired
   Student StudentService;

    @GetMapping("/welcome")
    public String  getWelcome(){
        return "Welcome";
    }

    @GetMapping("/student")
    public Student getStudentById(@RequestParam("id") int id){
        if(!studentDb.containsKey(id)){
            return null;
        }
        return studentDb.get(id);
    }

    @PostMapping("/student")
    public String addStudent(@RequestBody Student student){
        if(studentDb.containsKey(student.getId())){
            return "Student already added";
        }
        studentDb.put(student.getId(),student);
        return "student added successfully";
    }

    @GetMapping("/student/{id}")
    public Student getStudentByIdPath(@PathVariable("id")int id){
        if(!studentDb.containsKey(id)){
            return null;
        }
        return studentDb.get(id);
    }
    @PutMapping("/student/id/{id}/age/{age}")
    public String updateAge(@PathVariable("id") int id,@PathVariable("age") int age){
        if(!studentDb.containsKey(id)){
            return "Invalid id";
        }
        Student existingStudent=studentDb.get(id);
        existingStudent.setAge(age);
        studentDb.put(id,existingStudent);
        return "Age updated successful";
    }

    @PutMapping("/student")
    public String updateAgeRequestParam(@RequestParam("id") int id,@RequestParam("age") int age){
        if(!studentDb.containsKey(id)){
            return "Invalid id";
        }
        Student existingStudent=studentDb.get(id);
        existingStudent.setAge(age);
        studentDb.put(id,existingStudent);
        return "Age updated successful";
    }
}
