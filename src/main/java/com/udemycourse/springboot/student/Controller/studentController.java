package com.udemycourse.springboot.student.Controller;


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
    public String addStudent(@RequestBody Student student) {
        students.add(student);
        return "Student added successfully";
    }

// 3 endpoint put:
    @PutMapping("/update/{index}")
    public String updateStudent(@PathVariable int index , @RequestBody Student student){
       students.set(index, student);
       return "Student updated successfully";
    }

 // 4 endpoint delete
    @DeleteMapping("/delete/{index}")
    public String deleteStudent(@PathVariable int index){
    students.remove(index);
    return "Student deleted successfully";
    }


// 5 classifyStudent endpoint

    @GetMapping("/classify/{index}")
    public String classifyStudent(@PathVariable int index){
        double gpa = students.get(index).getGpa();
        if (gpa >= 4.5) {
            return "Honors Category: Excellent";
        } else if (gpa >= 3.75) {
            return "Honors Category: Very Good";
        } else if (gpa >= 2.75) {
            return "Honors Category: Good";
        } else {
            return "Honors Category: Pass";
        }
    }

    // 5 AverageStudents endpoint
@GetMapping("/above-average")
public ArrayList<Student> getAboveAverageStudents() {
    double sum = 0;
    for (Student s : students) {
        sum = sum + s.getGpa();
    }
    double avg = sum / students.size();

    ArrayList<Student> result = new ArrayList<>();
    for (Student s : students) {
        if (s.getGpa() > avg) {
            result.add(s);
        }
    }

    return result;
}




}
