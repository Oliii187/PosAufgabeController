package net.iqconsultancy.exercise.students;

import java.time.LocalDateTime;

public record StudentNoteDto(String id, StudentNoteKindEnum kind, String text, LocalDateTime recordedAt) {

    public static StudentNoteDto from(StudentNote note) {
        return new StudentNoteDto(
                note.getId().value().toString(),
                note.getKind(),
                note.getText().value(),
                note.getRecordedAt());
    }
}
