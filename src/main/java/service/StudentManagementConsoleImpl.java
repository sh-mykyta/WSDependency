package service;

import data_access.StudentDao;
import model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import services.UserInputService;

import java.util.ArrayList;
import java.util.List;

@Component
public class StudentManagementConsoleImpl  implements StudentManagement {
    private List<Student> students;

    private final UserInputService scannerService;
    private final StudentDao studentDao;

    @Autowired
    public StudentManagementConsoleImpl(UserInputService scannerService, StudentDao studentDao) {
        this.scannerService = scannerService;
        this.studentDao = studentDao;
    }

    @Override
    public Student create(Student student) {
        students.add(student);
        return student;
    }

    @Override
    public Student save(Student student) {
        students.add(student);
        return student;
    }

    @Override
    public Student find(int id) {
       for (Student student : students) {
           if (student.getId() == id) {
               return student;
           }
       }
        return null;
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    @Override
    public Student edit(Student student) {
        for (Student stud : students) {
            if (stud.getId() == student.getId()) {
                stud.setName(student.getName());
                return stud;
            }
        }
        return null;
    }
}
