package com.rupesh.Students.StudentController;

import com.rupesh.Students.StudentDTO.StudentDTO;
import com.rupesh.Students.StudentService.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }

//    @GetMapping("allstudents")
//    public List<StudentDTO> getAllStudents(){
//        return studentService.AllStudents();
//    }

    @GetMapping(path = "/students/{id}")
    public StudentDTO getStudentbyId(@PathVariable("id") long id){
        return studentService.getStudentbyId(id);
    }

    @PostMapping(path ="/students/{id}")
    public StudentDTO setStudents(@RequestBody StudentDTO studentDTO){
        return studentService.setStudents(studentDTO);
    }

    @DeleteMapping(path ="/students/{id}")
    public boolean deleteStudentbyId(@PathVariable("id") long id){
        return studentService.deleteStudentbyId(id);
    }
}
