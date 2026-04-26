package com.udemycourse.springboot.student.Controller;


import com.udemycourse.springboot.student.ApiResponse.ApiResponse;
import com.udemycourse.springboot.student.Model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/students")
public class studentController {
    ArrayList<Student> students = new ArrayList<Student>();

    //1 endpoint Get:

    @GetMapping("/get")
    public ArrayList<Student> getStudents() {
        return students;
    }

    //2 endpoint post:

    @PostMapping("/add")
    public ApiResponse addStudent(@RequestBody Student student) {
        students.add(student);
        return new ApiResponse("Student added successfully");
    }

// 3 endpoint put:
    @PutMapping("/update/{index}")
    public ApiResponse updateStudent(@PathVariable int index , @RequestBody Student student){
       students.set(index, student);
       return new ApiResponse("Student updated successfully");
    }

 // 4 endpoint delete
    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteStudent(@PathVariable int index){
    students.remove(index);
    return new ApiResponse("Student deleted successfully");
    }


// 5 classifyStudent endpoint

    @GetMapping("/classify/{index}")
    public ApiResponse classifyStudent(@PathVariable int index){
        double gpa = students.get(index).getGpa();
        if (gpa >= 4.5) {
            return new ApiResponse("Honors Category: Excellent");
        } else if (gpa >= 3.75) {
            return new ApiResponse("Honors Category: Very Good");
        } else if (gpa >= 2.75) {
            return new ApiResponse("Honors Category: Good");
        } else {
            return new ApiResponse("Honors Category: Pass");
        }
    }

    // 5 AverageStudents endpoint
@GetMapping("/above-average")
public ArrayList<Student> getAboveAverageStudents() {
    ArrayList<Student> result = new ArrayList<>();
    if (students.isEmpty()) {
        return result;
    }
    double sum = 0;

    for (Student s : students) {
        sum = sum + s.getGpa();
    }

    double avg = sum / students.size();

    for (Student s : students) {
        if (s.getGpa() > avg) {
            result.add(s);
        }
    }
    return result;
}



}
