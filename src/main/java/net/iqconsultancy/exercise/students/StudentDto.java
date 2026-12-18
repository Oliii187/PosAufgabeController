package net.iqconsultancy.exercise.students;

import java.time.LocalDate;
import java.util.List;

public record StudentDto(
        String id,
        String ref,
        String firstName,
        String lastName,
        String email,
        String company,
        String phone,
        PostalAddressDto homeAddress,
        PostalAddressDto correspondenceAddress,
        LocalDate registeredOn,
        StudentStatusEnum status,
        boolean active,
        List<StudentNoteDto> notes
) {

    public static StudentDto from(Student student) {
        return new StudentDto(
                student.getId().value().toString(),
                student.getRef().value(),
                student.getFirstName().value(),
                student.getLastName().value(),
                student.getEmail().value(),
                student.getCompany() == null ? null : student.getCompany().value(),
                student.getPhone() == null ? null : student.getPhone().value(),
                PostalAddressDto.from(student.getHomeAddress()),
                student.getCorrespondenceAddress() == null
                        ? null
                        : PostalAddressDto.from(student.getCorrespondenceAddress()),
                student.getRegisteredOn(),
                student.getStatus(),
                student.isActive(),
                student.getNotes().stream().map(StudentNoteDto::from).toList());
    }
}
