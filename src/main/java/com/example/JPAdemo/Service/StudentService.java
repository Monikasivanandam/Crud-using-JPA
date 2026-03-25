package com.example.JPAdemo.Service;
import com.example.JPAdemo.model.Student;
import com.example.JPAdemo.repositry.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
@Autowired
    StudentRepo studentRepo;
    public List<Student> getAllStudents() {

        return studentRepo.findAll();
    }
   public Student addStudent(Student student){
       return studentRepo.save(student);
   }

    public Student getStudentByRno(int rno) {
         return studentRepo.findById(rno).orElse(null);
    }

    public Student updateStudent(Student student) {

        return studentRepo.save(student);
    }

    public void deleteStudentByRno(int rno) {
         studentRepo.deleteById(rno);

    }
    public void clearStudents(){
        studentRepo.deleteAll();
    }
   public List<Student> getStudentsByTechnology(String technology){

        return studentRepo.findByTechnology(technology);
   }

   public List<Student> getStudentsByGenderAndTechnology(String gender,String technology){
        return studentRepo.findByGenderAndTechnology(gender,technology);
   }
}
