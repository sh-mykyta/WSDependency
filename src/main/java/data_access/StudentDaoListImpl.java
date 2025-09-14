package data_access;

import model.Student;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class StudentDaoListImpl implements StudentDao{
    private final List<Student> students = new ArrayList<>();
    @Override
    public Student save(Student student) {
        students.add(student);
        return student;
    }

    @Override
    public Student findById(int id) {
        for(Student student: students){
            if (student.getId() == id){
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
    public void deleteById(int id) {
        students.removeIf(student -> student.getId() == id);
    }
}
