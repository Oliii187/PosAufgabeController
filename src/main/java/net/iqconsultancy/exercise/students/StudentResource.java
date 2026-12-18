package net.iqconsultancy.exercise.students;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import net.iqconsultancy.exercise.common.refs.StudentRef;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentResource {

    private final StudentPort studentPort;

    @GetMapping
    public List<StudentDto> findAll() {
        return studentPort.findAll().stream()
                .map(StudentDto::from)
                .toList();
    }

    @GetMapping("/{ref}")
    public ResponseEntity<StudentDto> findByRef(
            @PathVariable @NotBlank @Size(max = StudentRef.MAX_LENGTH) String ref) {
        return ResponseEntity.of(studentPort.findByRef(new StudentRef(ref)).map(StudentDto::from));
    }

    @PostMapping
    public ResponseEntity<StudentDto> create(@Valid @RequestBody CreateStudentCommand command) {
        Student created = studentPort.create(command.toStudent());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{ref}")
                .buildAndExpand(created.getRef().value())
                .toUri();
        return ResponseEntity.created(location).body(StudentDto.from(created));
    }
}
