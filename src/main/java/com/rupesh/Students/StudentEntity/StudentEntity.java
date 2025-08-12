package com.rupesh.Students.StudentEntity;

import jakarta.persistence.*;

@Entity
@Table(name = "Students")
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String name;

    private String Roll_no;

    private double percentage;

    private String Result;
}
