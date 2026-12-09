package com.orm;

import java.util.List;

import com.orm.dao.StudentDao;
import com.orm.entity.Student;

public class Main {
    public static void main(String[] args) {
        StudentDao studentDao = new StudentDao();
        Student student = new Student("Natalia", "Tara", "nt@e-itaca.com");
        studentDao.saveStudent(student);
        
        List<Student> students = studentDao.getStudents();

        students.forEach(s -> System.out.println(s.getFirstName()));
    }
}