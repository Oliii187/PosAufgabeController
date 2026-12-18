package net.iqconsultancy.exercise.students;

import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.SingleValue;

public record StudentLastName(String value) implements SingleValue<String> {

    public static final int MAX_LENGTH = 60;

    public StudentLastName {
        Guard.maxLength(Guard.notBlank(value, "studentLastName"), MAX_LENGTH, "studentLastName");
    }
}
