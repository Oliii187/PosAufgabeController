package net.iqconsultancy.exercise.students;

import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.SingleValue;

public record StudentPhone(String value) implements SingleValue<String> {

    public static final int MAX_LENGTH = 20;

    public StudentPhone {
        Guard.maxLength(Guard.notBlank(value, "studentPhone"), MAX_LENGTH, "studentPhone");
    }
}
