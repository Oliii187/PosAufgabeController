package net.iqconsultancy.exercise.common;

import java.math.BigDecimal;
import java.util.Collection;

public final class Guard {

    private Guard() {
    }

    public static <T> T notNull(T value, String name) {
        if (value == null) {
            throw new IllegalArgumentException(name + " must not be null");
        }
        return value;
    }

    public static String notBlank(String value, String name) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(name + " must not be blank");
        }
        return value;
    }

    public static String maxLength(String value, int max, String name) {
        if (value != null && value.length() > max) {
            throw new IllegalArgumentException(
                    name + " must have at most " + max + " characters, was " + value.length());
        }
        return value;
    }

    public static String exactLength(String value, int length, String name) {
        if (value != null && value.length() != length) {
            throw new IllegalArgumentException(
                    name + " must have exactly " + length + " characters, was " + value.length());
        }
        return value;
    }

    public static Integer maxDigits(Integer value, int digits, String name) {
        if (value != null && String.valueOf(Math.abs((long) value)).length() > digits) {
            throw new IllegalArgumentException(name + " must have at most " + digits + " digits, was " + value);
        }
        return value;
    }

    public static BigDecimal precision(BigDecimal value, int precision, int scale, String name) {
        if (value != null) {
            BigDecimal stripped = value.stripTrailingZeros();
            int fractionDigits = Math.max(stripped.scale(), 0);
            int integerDigits = stripped.precision() - stripped.scale();
            if (fractionDigits > scale || integerDigits > precision - scale) {
                throw new IllegalArgumentException(
                        name + " must fit P[" + precision + "," + scale + "], was " + value.toPlainString());
            }
        }
        return value;
    }

    public static <N extends Number & Comparable<N>> N notNegative(N value, N zero, String name) {
        if (value != null && value.compareTo(zero) < 0) {
            throw new IllegalArgumentException(name + " must not be negative, was " + value);
        }
        return value;
    }

    public static <C extends Comparable<C>> C inRange(C value, C min, C max, String name) {
        if (value != null && (value.compareTo(min) < 0 || value.compareTo(max) > 0)) {
            throw new IllegalArgumentException(
                    name + " must be between " + min + " and " + max + ", was " + value);
        }
        return value;
    }

    public static <C extends Collection<?>> C notEmpty(C value, String name) {
        if (value != null && value.isEmpty()) {
            throw new IllegalArgumentException(name + " must not be empty");
        }
        return value;
    }

    public static void isTrue(boolean condition, String message) {
        if (!condition) {
            throw new IllegalArgumentException(message);
        }
    }
}
