package net.iqconsultancy.exercise.students;

import net.iqconsultancy.exercise.common.refs.StudentRef;
import net.iqconsultancy.exercise.common.valueobjects.CityName;
import net.iqconsultancy.exercise.common.valueobjects.CountryCode;
import net.iqconsultancy.exercise.common.valueobjects.HouseNumber;
import net.iqconsultancy.exercise.common.valueobjects.PostalAddress;
import net.iqconsultancy.exercise.common.valueobjects.PostalCode;
import net.iqconsultancy.exercise.common.valueobjects.StreetName;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.endsWith;
import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(StudentResource.class)
class StudentResourceTest {

    private static final String STUDENTS_URL = "/students";
    private static final String STUDENT_URL = STUDENTS_URL + "/{ref}";
    private static final StudentRef REF = new StudentRef("STU-0001");

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private StudentPort studentPort;

    private static Student student() {
        return Student.builder()
                .ref(REF)
                .firstName(new StudentFirstName("Ada"))
                .lastName(new StudentLastName("Lovelace"))
                .email(new StudentEmail("ada@example.com"))
                .homeAddress(new PostalAddress(
                        new StreetName("Spengergasse"),
                        new HouseNumber("20"),
                        new PostalCode("1050"),
                        new CityName("Wien"),
                        new CountryCode("AT")))
                .registeredOn(LocalDate.of(2026, 12, 18))
                .status(StudentStatusEnum.ACTIVE)
                .build();
    }

    private static CreateStudentCommand.CreateStudentCommandBuilder command() {
        return CreateStudentCommand.builder()
                .ref("STU-0001")
                .firstName("Ada")
                .lastName("Lovelace")
                .email("ada@example.com")
                .homeAddress(new PostalAddressDto("Spengergasse", "20", "1050", "Wien", "AT"))
                .registeredOn(LocalDate.of(2026, 12, 18))
                .status(StudentStatusEnum.ACTIVE);
    }

    @Nested
    @DisplayName("GET")
    class GetTests {

        @Test
        void returnsAllStudents() throws Exception {
            when(studentPort.findAll()).thenReturn(List.of(student()));

            mockMvc.perform(get(STUDENTS_URL))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$", hasSize(1)))
                    .andExpect(jsonPath("$[0].ref").value("STU-0001"));
        }

        @Test
        void returnsStudentWhenFound() throws Exception {
            when(studentPort.findByRef(REF)).thenReturn(Optional.of(student()));

            mockMvc.perform(get(STUDENT_URL, REF.value()))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.ref").value("STU-0001"))
                    .andExpect(jsonPath("$.firstName").value("Ada"))
                    .andExpect(jsonPath("$.homeAddress.city").value("Wien"));
        }

        @Test
        void returns404WhenNotFound() throws Exception {
            when(studentPort.findByRef(any())).thenReturn(Optional.empty());

            mockMvc.perform(get(STUDENT_URL, "STU-9999"))
                    .andExpect(status().isNotFound());
        }
    }

    @Nested
    @DisplayName("POST")
    class PostTests {

        @Test
        void returns201Withlocation() throws Exception {
            when(studentPort.create(any())).thenAnswer(invocation -> invocation.getArgument(0));

            mockMvc.perform(post(STUDENTS_URL)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(command().build())))
                    .andExpect(status().isCreated())
                    .andExpect(header().string("Location", endsWith("/students/STU-0001")))
                    .andExpect(jsonPath("$.ref").value("STU-0001"));
        }

        @Test
        void returns40WhenEmailIsInvalid() throws Exception {
            mockMvc.perform(post(STUDENTS_URL)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(command().email("keine-email").build())))
                    .andExpect(status().isBadRequest());

            verifyNoInteractions(studentPort);
        }
    }
}
