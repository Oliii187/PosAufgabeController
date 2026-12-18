package net.iqconsultancy.exercise.students;

import net.iqconsultancy.exercise.common.refs.StudentRef;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService implements StudentPort {

    @Override
    public List<Student> findAll() {
        throw new UnsupportedOperationException("findAll");
    }

    @Override
    public Optional<Student> findByRef(StudentRef ref) {
        throw new UnsupportedOperationException("findByRef");
    }

    @Override
    public Student create(Student student) {
        throw new UnsupportedOperationException("create");
    }
}
