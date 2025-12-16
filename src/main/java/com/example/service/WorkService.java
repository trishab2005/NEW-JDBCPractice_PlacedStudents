package com.example.service;

import com.example.model.PlacedStudent;
import com.example.model.Student;

import java.util.List;

public interface WorkService {
    public List<Student> addStudent();
    public void displayAllStudents(List<Student> v);
    public void displayAllStudentsByA(List<Student> v);
    public void displayAllStudentsByAddress(List<Student> v);
    public void displayAllStudentsByNameAndDegree(List<Student> v);
    public List<PlacedStudent> displayAllStudentsByCGPA(List<Student> v);

    public boolean insertDB(List<PlacedStudent>lp);
}
