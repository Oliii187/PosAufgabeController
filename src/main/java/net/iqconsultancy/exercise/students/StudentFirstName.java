package net.iqconsultancy.exercise.students;

import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.SingleValue;

public record StudentFirstName(String value) implements SingleValue<String> {

    public static final int MAX_LENGTH = 60;

    public StudentFirstName {
        Guard.maxLength(Guard.notBlank(value, "studentFirstName"), MAX_LENGTH, "studentFirstName");
    }
}
