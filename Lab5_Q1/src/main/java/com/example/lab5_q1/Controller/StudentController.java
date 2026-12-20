package com.example.lab5_q1.Controller;

import com.example.lab5_q1.Api.ApiResponse;
import com.example.lab5_q1.Model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController {

    //Create Array
    ArrayList<Student> students = new ArrayList<>();

    //point 1:Display all students.
    @GetMapping("/get-students")
    public ArrayList<Student> getStudents() {
        return students;
    }

    //point 2:Create new student
    @PostMapping("/add-students")
    public ApiResponse addStudents(@RequestBody Student student) {
        students.add(student);
        return new ApiResponse("Add students successfully");
    }

    //point 3:Update a student
    @PutMapping("/update-students/{index}")
    public ApiResponse updateStudents(@PathVariable int index, @RequestBody Student student) {
        students.set(index, student);
        return new ApiResponse("Update students successfully");
    }

    //point 4:Delete a student
    @DeleteMapping("/delete-students/{index}")
    public ApiResponse deleteStudents(@PathVariable int index) {
        students.remove(index);
        return new ApiResponse("Deleted student successfully");
    }

    //point 5: Classify students (Honors)
    @GetMapping("/classify-students")
    public ArrayList<Student> classifyStudents() {
        ArrayList<Student> honors = new ArrayList<>();
        for (Student s : students) {
            if (s.getGpa() >= 4.50 && s.getGpa() <= 5.0) {
                honors.add(s);
            }
        }
        return honors;
    }

    //point 6: Display students above average
    @GetMapping("/group-students")
    public ArrayList<Student> groupOfStudents() {
        double sum = 0;
        for (Student s : students) {
            sum += s.getGpa();
        }
        double average = sum / students.size();

        ArrayList<Student> averageList = new ArrayList<>();
        for (Student s : students) {
            if (s.getGpa() > average) {
                averageList.add(s);
            }
        }
        return averageList;
    }
}
