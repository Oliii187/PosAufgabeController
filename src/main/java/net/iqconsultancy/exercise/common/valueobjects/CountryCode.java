package net.iqconsultancy.exercise.common.valueobjects;

import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.SingleValue;

public record CountryCode(String value) implements SingleValue<String> {

    public static final int LENGTH = 2;

    public CountryCode {
        Guard.exactLength(Guard.notBlank(value, "countryCode"), LENGTH, "countryCode");
    }
}
