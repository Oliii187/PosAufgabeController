package net.iqconsultancy.exercise.students;

import net.iqconsultancy.exercise.common.refs.StudentRef;

import java.util.List;
import java.util.Optional;

public interface StudentPort {

    List<Student> findAll();

    Optional<Student> findByRef(StudentRef ref);

    Student create(Student student);
}
