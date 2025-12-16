package com.example;

import com.example.model.PlacedStudent;
import com.example.model.Student;
import com.example.service.WorkService;
import com.example.service.impl.WorkServiceImpl;

import java.util.List;

public class Test {
    public static void main(String[] args) {   // must be public static void main(String[] args) [web:11][web:14]
        IO.println("hello");

        WorkService s = new WorkServiceImpl();
        List<Student> students = s.addStudent();

        IO.println("=== All students ===");
        s.displayAllStudents(students);

        IO.println("=== Name starts with A ===");
        s.displayAllStudentsByA(students);

        IO.println("=== Address = Pune ===");
        s.displayAllStudentsByAddress(students);

        IO.println("=== Name starts with S and degree B.Tech ===");
        s.displayAllStudentsByNameAndDegree(students);

        IO.println("=== Placed students with CGPA >= 8.0 (CTS) ===");
        List<PlacedStudent> placed = s.displayAllStudentsByCGPA(students);
        placed.forEach(IO::println);

        boolean inserted = s.insertDB(placed);  // pass list argument
        IO.println("Inserted into DB: " + inserted);
    }
}
