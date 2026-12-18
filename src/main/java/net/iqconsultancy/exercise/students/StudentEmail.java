package net.iqconsultancy.exercise.students;

import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.SingleValue;

public record StudentEmail(String value) implements SingleValue<String> {

    public static final int MAX_LENGTH = 160;

    public StudentEmail {
        Guard.maxLength(Guard.notBlank(value, "studentEmail"), MAX_LENGTH, "studentEmail");
    }
}
