package com.rupesh.Students.StudentDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class StudentDTO {

    private long id;

    private String name;

    private String Roll_no;

    private double percentage;

    private String Result;

    public StudentDTO(long id, String name, String Roll_no, double percentage, String Result) {
        this.id = id;
        this.name = name;
        this.Roll_no = Roll_no;
        this.percentage = percentage;
        this.Result = Result;
    }
}
