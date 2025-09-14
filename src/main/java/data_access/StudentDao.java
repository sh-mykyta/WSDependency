package data_access;

import model.Student;

import java.util.List;

public interface StudentDao {
    Student save(Student student);
    Student findById(int id);
    List<Student> findAll();
    void deleteById(int id);
}
