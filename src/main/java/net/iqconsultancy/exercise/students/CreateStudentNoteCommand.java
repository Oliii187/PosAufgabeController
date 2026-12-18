package net.iqconsultancy.exercise.students;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record CreateStudentNoteCommand(
        @NotNull StudentNoteKindEnum kind,
        @NotBlank @Size(max = NoteText.MAX_LENGTH) String text,
        @NotNull LocalDateTime recordedAt
) {

    public StudentNote toStudentNote() {
        return StudentNote.builder()
                .kind(kind)
                .text(new NoteText(text))
                .recordedAt(recordedAt)
                .build();
    }
}
