package net.iqconsultancy.exercise.students;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import net.iqconsultancy.exercise.common.refs.StudentRef;

import java.time.LocalDate;
import java.util.List;

@Builder
public record CreateStudentCommand(
        @NotBlank @Size(max = StudentRef.MAX_LENGTH) String ref,
        @NotBlank @Size(max = StudentFirstName.MAX_LENGTH) String firstName,
        @NotBlank @Size(max = StudentLastName.MAX_LENGTH) String lastName,
        @NotBlank @Email @Size(max = StudentEmail.MAX_LENGTH) String email,
        @Size(max = CompanyName.MAX_LENGTH) String company,
        @Size(max = StudentPhone.MAX_LENGTH) String phone,
        @NotNull @Valid PostalAddressDto homeAddress,
        @Valid PostalAddressDto correspondenceAddress,
        @NotNull LocalDate registeredOn,
        @NotNull StudentStatusEnum status,
        Boolean active,
        List<@NotNull @Valid CreateStudentNoteCommand> notes
) {

    public CreateStudentCommand {
        notes = notes == null ? List.of() : notes;
    }

    public Student toStudent() {
        return Student.builder()
                .ref(new StudentRef(ref))
                .firstName(new StudentFirstName(firstName))
                .lastName(new StudentLastName(lastName))
                .email(new StudentEmail(email))
                .company(company == null || company.isBlank() ? null : new CompanyName(company))
                .phone(phone == null || phone.isBlank() ? null : new StudentPhone(phone))
                .homeAddress(homeAddress.toPostalAddress())
                .correspondenceAddress(correspondenceAddress == null ? null : correspondenceAddress.toPostalAddress())
                .registeredOn(registeredOn)
                .status(status)
                .active(active)
                .notes(notes.stream().map(CreateStudentNoteCommand::toStudentNote).toList())
                .build();
    }
}
