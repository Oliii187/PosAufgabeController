package net.iqconsultancy.exercise.common.refs;

import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.SingleValue;

public record StudentRef(String value) implements SingleValue<String> {

    public static final int MAX_LENGTH = 14;

    public StudentRef {
        Guard.maxLength(Guard.notBlank(value, "studentRef"), MAX_LENGTH, "studentRef");
    }
}
