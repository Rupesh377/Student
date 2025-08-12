package com.rupesh.Students.StudentRepository;

import com.rupesh.Students.StudentEntity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity , Long> {

}
