package com.example.service.impl;

import com.example.config.DBCon;
import com.example.model.PlacedStudent;
import com.example.model.Student;
import com.example.service.WorkService;

import java.sql.*;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

public class WorkServiceImpl implements WorkService {
    private List<Student> students=new ArrayList<>();

    @Override
    public List<Student> addStudent() {
                        students.add(new Student(1,  "Aarav Sharma",   "Pune",        "B.Tech", 8.7,  true,  "CTS"));
                        students.add(new Student(2,  "Neha Verma",     "Pune",      "B.Tech",  9.1,  true,  "CTS"));
                        students.add(new Student(3,  "Rohan Mehta",    "Delhi",       "B.E",   7.9,  false, null));
                        students.add(new Student(4,  "Simran Kaur",    "Chennai",  "BCA",        8.3,  false,  null));
                        students.add(new Student(5,  "Vikram Singh",   "Pune",      "B.Sc",    7.2,  false, null));
                        students.add(new Student(6,  "Priya Nair",     "Kochi",       "B.Tech", 9.3,  true,  "CTS"));
                        students.add(new Student(7,  "Aditya Rao",     "Bengalore",   "B.Tech", 8.0,  true,  "CTS"));
                        students.add(new Student(8,  "Kriti Patel",    "Kolkata",   "B.Tech",  7.5,  false, "CTS"));
                        students.add(new Student(9,  "Manish Gupta",   "Pune",     "BCA",        8.1,  false,  null));
                        students.add(new Student(10, "Ananya Das",     "Kolkata",     "B.Sc",    8.9,  false,  null));

        return students;
    }

    @Override
    public void displayAllStudents(List<Student> v) {
        v.forEach(IO::println);

    }

    @Override
    public void displayAllStudentsByA(List<Student> v) {
        v.stream()
                .filter(p->p.getName().startsWith("A"))
                .forEach(IO::println);
    }

    @Override
    public void displayAllStudentsByAddress(List<Student> v) {
        v.stream()
                .filter(m->m.getAddress().equals("Pune"))
                .forEach(IO::println);
    }

    @Override
    public void displayAllStudentsByNameAndDegree(List<Student> v) {
        v.stream()
                .filter(q -> q.getName().startsWith("S"))
                .filter(q -> "B.Tech".equalsIgnoreCase(q.getDegree()))
                .forEach(IO::println);
    }


    @Override
    public List<PlacedStudent> displayAllStudentsByCGPA(List<Student> v) {
        return v.stream()
                .filter(q->q.getCgpa()>=8.0)
                .map(r->new PlacedStudent(r.getRoll(),r.getName(),r.getAddress(),r.getDegree(),r.getCgpa(),true,"CTS"))
                .toList();
    }

    @Override
    public boolean insertDB(List<PlacedStudent> lp) {
        boolean result = false;
        String sql = "insert into splaced (roll, name, degree, cgpa, company) values (?,?,?,?,?)";

        try (Connection con = DBCon.makeCon();
             PreparedStatement ps = con.prepareStatement(sql);
             Statement st = con.createStatement()) {

            con.setAutoCommit(false);

            for (PlacedStudent s : lp) {
                ps.setInt(1, s.getRoll());
                ps.setString(2, s.getName());
                ps.setString(3, s.getDegree());
                ps.setDouble(4, s.getCgpa());
                ps.setString(5, s.getCompany());
                ps.addBatch();
            }

            ps.executeBatch();
            con.commit();

            try (ResultSet rs = st.executeQuery("select 1 from splaced fetch first 1 rows only")) {
                if (rs.next()) {
                    result = true;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (Exception p) {
            IO.println("general error");
        }
        return result;
    }

}
