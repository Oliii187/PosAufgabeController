package net.iqconsultancy.exercise.students;

import net.iqconsultancy.exercise.common.refs.StudentRef;
import net.iqconsultancy.exercise.common.valueobjects.CityName;
import net.iqconsultancy.exercise.common.valueobjects.CountryCode;
import net.iqconsultancy.exercise.common.valueobjects.PostalAddress;
import net.iqconsultancy.exercise.common.valueobjects.PostalCode;
import net.iqconsultancy.exercise.common.valueobjects.StreetName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StudentTest {

    @Test
    void optional_attributes_may_be_missing_and_active_defaults_to_true() {
        Student student = validStudent().build();

        assertThat(student.getId()).isNotNull();
        assertThat(student.isActive()).isTrue();
        assertThat(student.getNotes()).isEmpty();
        assertThat(student.getCompany()).isNull();
        assertThat(student.getPhone()).isNull();
        assertThat(student.getCorrespondenceAddress()).isNull();
    }

    @Test
    void mandatory_attributes_are_checked() {
        assertThatThrownBy(() -> validStudent().email(null).build()).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> validStudent().homeAddress(null).build()).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ref_has_at_most_14_characters() {
        assertThat(new StudentRef("S".repeat(14)).value()).hasSize(14);
        assertThatThrownBy(() -> new StudentRef("S".repeat(15))).isInstanceOf(IllegalArgumentException.class);
    }

    private static Student.StudentBuilder validStudent() {
        return Student.builder()
                .ref(new StudentRef("STU-0001"))
                .firstName(new StudentFirstName("Ada"))
                .lastName(new StudentLastName("Lovelace"))
                .email(new StudentEmail("ada@example.com"))
                .homeAddress(new PostalAddress(new StreetName("Spengergasse"), null,
                        new PostalCode("1050"), new CityName("Wien"), new CountryCode("AT")))
                .registeredOn(LocalDate.of(2026, 12, 18))
                .status(StudentStatusEnum.ACTIVE);
    }
}
