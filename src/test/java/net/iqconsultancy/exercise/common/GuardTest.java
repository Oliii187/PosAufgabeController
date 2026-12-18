package net.iqconsultancy.exercise.common;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class GuardTest {

    @Test
    void notNull_rejects_null() {
        assertThatThrownBy(() -> Guard.notNull(null, "x")).isInstanceOf(IllegalArgumentException.class);
        assertThat(Guard.notNull("a", "x")).isEqualTo("a");
    }

    @Test
    void notBlank_rejects_blank() {
        assertThatThrownBy(() -> Guard.notBlank("  ", "x")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void maxLength_lets_null_pass_and_checks_length() {
        assertThat(Guard.maxLength(null, 3, "x")).isNull();
        assertThat(Guard.maxLength("abc", 3, "x")).isEqualTo("abc");
        assertThatThrownBy(() -> Guard.maxLength("abcd", 3, "x")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void maxDigits_checks_integer_precision() {
        assertThat(Guard.maxDigits(999_999, 6, "x")).isEqualTo(999_999);
        assertThatThrownBy(() -> Guard.maxDigits(1_000_000, 6, "x")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void precision_checks_decimal_precision_and_scale() {
        assertThat(Guard.precision(new BigDecimal("123456789012.123"), 15, 3, "x")).isNotNull();
        assertThatThrownBy(() -> Guard.precision(new BigDecimal("1.1234"), 15, 3, "x"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Guard.precision(new BigDecimal("1234567890123"), 15, 3, "x"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void notEmpty_rejects_empty_collection() {
        assertThatThrownBy(() -> Guard.notEmpty(List.of(), "x")).isInstanceOf(IllegalArgumentException.class);
    }
}
