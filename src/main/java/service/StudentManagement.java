package service;

import model.Student;

import java.util.List;

public interface StudentManagement {
    Student create(Student student);
    Student save(Student student);
    Student find(int id);
    List<Student> findAll();
    Student edit(Student student);
}
