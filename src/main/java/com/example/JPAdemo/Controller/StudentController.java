package com.example.JPAdemo.Controller;

import com.example.JPAdemo.Service.StudentService;
import com.example.JPAdemo.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    StudentService studentService;


    @GetMapping("/students")
    public List<Student> getAllStudents(){
         return studentService.getAllStudents();
    }


    @GetMapping("/student/{rno}")
    public ResponseEntity<Student> getStudentByRno(@PathVariable("rno")int rno){
        Student student= studentService.getStudentByRno(rno);
        if(student==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }return new ResponseEntity<>(student,HttpStatus.OK);
    }


    @PostMapping("/students")
    public ResponseEntity<String> addStudent(@RequestBody Student student){
        studentService.addStudent(student);
       return new ResponseEntity<>("Added",HttpStatus.CREATED) ;

    }

    @PutMapping("/students")
    public String updateStudent(@RequestBody Student student){
        studentService.updateStudent(student);
        return "Updated";
    }


    @DeleteMapping("/students/{rno}")
    public String deleteStudent(@PathVariable int rno){
        studentService.deleteStudentByRno(rno);
        return "deleted";
    }

    @DeleteMapping("/students/clear")
    public String deleteStudent(){
        studentService.clearStudents();
        return "cleared records";
    }
@GetMapping("/students/technology/{tech}")
    public List<Student> getStudentsByTechnology(@PathVariable("tech") String technology){
        return studentService.getStudentsByTechnology(technology);
    }
    @PostMapping("/students/filter")
    public List<Student> getStudentsByGenderAndTechnology(@Param("gender") String gender,

    @Param("technology")String technology){
        return studentService.getStudentsByGenderAndTechnology(gender,technology);

    }
}


