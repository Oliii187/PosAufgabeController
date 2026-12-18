package net.iqconsultancy.exercise.common;

import java.util.Arrays;

public interface CodedEnum {

    String code();

    static <E extends Enum<E> & CodedEnum> E fromCode(Class<E> type, String code) {
        Guard.notNull(code, "code");
        return Arrays.stream(type.getEnumConstants())
                .filter(e -> e.code().equals(code))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Unknown code '" + code + "' for " + type.getSimpleName()));
    }
}
