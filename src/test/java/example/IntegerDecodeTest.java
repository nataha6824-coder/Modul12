package example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class IntegerDecodeTest {

    // 1. Проверяем обычное положительное десятичное число
    @Test
    void testPositiveDecimal() {
        assertEquals(123, Integer.decode("123"));
    }

    // 2. Проверяем положительный знак
    @Test
    void testPositiveSign() {
        assertEquals(123, Integer.decode("+123"));
    }

    // 3. Проверяем отрицательный знак
    @Test
    void testNegativeSign() {
        assertEquals(-123, Integer.decode("-123"));
    }

    // 4. Проверяем шестнадцатеричный формат с префиксом 0x
    @Test
    void testHexadecimalLowercase() {
        assertEquals(123, Integer.decode("0x7B"));
    }

    // 5. Проверяем шестнадцатеричный формат с префиксом 0X
    @Test
    void testHexadecimalUppercase() {
        assertEquals(123, Integer.decode("0X7B"));
    }

    // 6. Проверяем шестнадцатеричный формат с символом #
    @Test
    void testHexadecimalHash() {
        assertEquals(123, Integer.decode("#7B"));
    }

    // 7. Проверяем восьмеричную систему счисления
    @Test
    void testOctal() {
        assertEquals(123, Integer.decode("0173"));
    }

    // 8. Проверяем отрицательное шестнадцатеричное число
    @Test
    void testNegativeHexadecimal() {
        assertEquals(-123, Integer.decode("-0x7B"));
    }

    // 9. Проверяем отрицательное восьмеричное число
    @Test
    void testNegativeOctal() {
        assertEquals(-123, Integer.decode("-0173"));
    }

    // 10. Проверяем число с ведущим нулём, состоящее из одного нуля
    @Test
    void testZero() {
        assertEquals(0, Integer.decode("0"));
    }

    // 11. Проверяем минимальное значение Integer.
    // Этот случай проверяет дополнительную ветку catch.
    @Test
    void testMinValue() {
        assertEquals(Integer.MIN_VALUE,
                Integer.decode("-2147483648"));
    }

    // 12. Проверяем максимальное значение Integer
    @Test
    void testMaxValue() {
        assertEquals(Integer.MAX_VALUE,
                Integer.decode("2147483647"));
    }

    // 13. Проверяем минимальное значение в шестнадцатеричном формате
    @Test
    void testMinValueHexadecimal() {
        assertEquals(Integer.MIN_VALUE,
                Integer.decode("-0x80000000"));
    }

    // 14. Проверяем строки, которые должны вызвать NumberFormatException
    @ParameterizedTest
    @ValueSource(strings = {
            "",
            "+",
            "-",
            "0x",
            "0X",
            "#",
            "08",
            "0xG",
            "2147483648",
            "-2147483649",
            "0x80000000",
            "0x-1",
            "0x+1",
            "#-1",
            "#+1",
            "1 2",
            " 123",
            "123 ",
            "1_000"
    })
    void testInvalidStrings(String input) {
        assertThrows(
                NumberFormatException.class,
                () -> Integer.decode(input)
        );
    }

    // 15. Проверяем передачу null.
    // Метод не принимает null и выбрасывает NullPointerException.
    @Test
    void testNull() {
        assertThrows(
                NullPointerException.class,
                () -> Integer.decode(null)
        );
    }
}