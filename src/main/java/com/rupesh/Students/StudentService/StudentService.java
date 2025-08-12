package com.rupesh.Students.StudentService;

import com.rupesh.Students.StudentDTO.StudentDTO;
import com.rupesh.Students.StudentEntity.StudentEntity;
import com.rupesh.Students.StudentRepository.StudentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private  StudentRepository studentRepository;
    private ModelMapper modelMapper;

    public  StudentService(StudentRepository studentRepository , ModelMapper modelMapper){
        this.studentRepository=studentRepository;
        this.modelMapper=modelMapper;
    }


    public StudentDTO getStudentbyId(long id) {
        StudentEntity studentEntity=studentRepository.getById(id);
        return modelMapper.map(studentEntity , StudentDTO.class);
    }

    public StudentDTO setStudents(StudentDTO studentDTO) {
        StudentEntity studentEntity=modelMapper.map(studentDTO , StudentEntity.class);
        return modelMapper.map(studentRepository.save(studentEntity), StudentDTO.class);
    }

    public boolean deleteStudentbyId(long id) {
        boolean isPresent=studentRepository.existsById(id);
        if(!isPresent) return false;
        studentRepository.deleteById(id);
        return true;
    }
}
