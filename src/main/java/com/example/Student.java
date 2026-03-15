//POJO Student class to be used in project to create a CRUD operation on Student Management System
//@Author Binit developed it on 15th March 2026
package com.example;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class Student {
    private int id;
    private String name;
    private String course;
    private int marks;

    //This method will initialize any student property
   public void setData(int id, String name, String course, int marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    //This method will display the properties of a Student
    public void display()
    {
        IO.println(this.id + " " + this.name + " " + this.course + " " + this.marks);
    }


}
