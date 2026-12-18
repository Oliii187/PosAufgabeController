package net.iqconsultancy.exercise.students;

import io.hypersistence.tsid.TSID;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Singular;
import net.iqconsultancy.exercise.common.EntityId;
import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.refs.StudentRef;
import net.iqconsultancy.exercise.common.valueobjects.PostalAddress;

import java.time.LocalDate;
import java.util.List;

@Getter
@EqualsAndHashCode(of = "id")
public class Student {

    public record StudentId(TSID value) implements EntityId {

        public StudentId {
            Guard.notNull(value, "studentId");
        }

        public static StudentId next() {
            return new StudentId(EntityId.nextTsid());
        }
    }

    private final StudentId id;
    private final StudentRef ref;
    private final StudentFirstName firstName;
    private final StudentLastName lastName;
    private final StudentEmail email;
    private final CompanyName company;
    private final StudentPhone phone;
    private final PostalAddress homeAddress;
    private final PostalAddress correspondenceAddress;
    private final LocalDate registeredOn;
    private final StudentStatusEnum status;
    private final boolean active;
    private final List<StudentNote> notes;

    @Builder
    public Student(StudentRef ref,
                   StudentFirstName firstName,
                   StudentLastName lastName,
                   StudentEmail email,
                   CompanyName company,
                   StudentPhone phone,
                   PostalAddress homeAddress,
                   PostalAddress correspondenceAddress,
                   LocalDate registeredOn,
                   StudentStatusEnum status,
                   Boolean active,
                   @Singular List<StudentNote> notes) {
        this.id = StudentId.next();
        this.ref = Guard.notNull(ref, "ref");
        this.firstName = Guard.notNull(firstName, "firstName");
        this.lastName = Guard.notNull(lastName, "lastName");
        this.email = Guard.notNull(email, "email");
        this.company = company;
        this.phone = phone;
        this.homeAddress = Guard.notNull(homeAddress, "homeAddress");
        this.correspondenceAddress = correspondenceAddress;
        this.registeredOn = Guard.notNull(registeredOn, "registeredOn");
        this.status = Guard.notNull(status, "status");
        this.active = active == null || active;
        this.notes = List.copyOf(Guard.notNull(notes, "notes"));
    }
}
