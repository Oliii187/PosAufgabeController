package net.iqconsultancy.exercise.students;

import io.hypersistence.tsid.TSID;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import net.iqconsultancy.exercise.common.EntityId;
import net.iqconsultancy.exercise.common.Guard;

import java.time.LocalDateTime;

@Getter
@EqualsAndHashCode(of = "id")
public class StudentNote {

    public record StudentNoteId(TSID value) implements EntityId {

        public StudentNoteId {
            Guard.notNull(value, "studentNoteId");
        }

        public static StudentNoteId next() {
            return new StudentNoteId(EntityId.nextTsid());
        }
    }

    private final StudentNoteId id;
    private final StudentNoteKindEnum kind;
    private final NoteText text;
    private final LocalDateTime recordedAt;

    @Builder
    public StudentNote(StudentNoteKindEnum kind, NoteText text, LocalDateTime recordedAt) {
        this.id = StudentNoteId.next();
        this.kind = Guard.notNull(kind, "kind");
        this.text = Guard.notNull(text, "text");
        this.recordedAt = Guard.notNull(recordedAt, "recordedAt");
    }
}
