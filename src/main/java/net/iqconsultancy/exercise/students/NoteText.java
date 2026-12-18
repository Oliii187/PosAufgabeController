package net.iqconsultancy.exercise.students;

import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.SingleValue;

public record NoteText(String value) implements SingleValue<String> {

    public static final int MAX_LENGTH = 1000;

    public NoteText {
        Guard.maxLength(Guard.notBlank(value, "noteText"), MAX_LENGTH, "noteText");
    }
}
