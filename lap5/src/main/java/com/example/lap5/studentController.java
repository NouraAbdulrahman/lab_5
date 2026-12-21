package com.example.lap5;


import org.springframework.web.bind.annotation.*;
import org.yaml.snakeyaml.events.Event;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/vi/student")
public class studentController {
    ArrayList<Student>students=new ArrayList<>();
    @GetMapping("/get")
    public ArrayList<Student>get(){
        return students;
    }
    @POSTMapping("/add")
    public String addStudent(@RequestBody Student student){
        for (Student s : students) {
            if (s.getID().equals(student.getID())) {
                  return "Student added successfully";
              
            }
        }

        students.add(student);
    }
    @PutMapping("/update/{ID}")
    public String updateStudent(@PathVariable String ID, @RequestBody Student student) {

        for (Student s : students) {

            if (s.getID().equals(ID)) {
               s.setDegree(student.getDegree());
               s.setAge(student.getAge());
               s.setName(student.getName());
               s.setGPA(student.getGPA());
                return "Student updated successfully";
            }
        }

        return "Student not found";

    }
        @DELETEtMapping("/delete/{ID}")
    public String deleteStudent(@PathVariable String ID){
        for (Student s:students){
            if (s.getID().equals(ID)){
                students.remove(s);
                return "student remove successfully";
            }
        }
            return "Student not found";

    }

    @GetMapping("/honors/{ID}")
    public String classifyStudent(@PathVariable String ID) {

        for (Student s : students) {

            if (s.getID().equals(ID)) {

                double GPA = s.getGPA();

                if (GPA >= 3.75) {
                    return "First Honors";
                } else if (GPA >= 3.25) {
                    return "Second Honors";
                } else {
                    return "No Honors";
                }
            }
        }

        return "Student not found";
    }


    @GetMapping("/above-average")
    public ArrayList<Student> getAboveAverage() {

        ArrayList<Student> result = new ArrayList<>();

        if (students.isEmpty()) {
            return result;
        }

        double sum = 0;

        for (Student s : students) {
            sum += s.getGPA();
        }

        double average = sum / students.size();

        for (Student s : students) {

            if (s.getGPA() > average) {
                result.add(s);
            }
        }

        return result;
    }

}
