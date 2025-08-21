package task2;

import com.sun.jdi.connect.Connector;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ValidateUserNameTest extends SetUp{
    /*
    Имя должно быть не пустым и начинаться с заглавной буквы

    Позитивные кейсы - true
    С заглавной буквы

    Угловые - true
    Двойное имя
    с символами
    с пробелами
    с цифрами
    одна заглавная буква

    Негативные кейсы - InvalidUserException
    Пустое("", " ")
    Со строчной буквы
    с цифры
    со знака
   null - значение имени

   null как параметр user - NullPointerException

     */

    static Stream<Arguments> generateValidUserName() {
        return Stream.of(
                Arguments.of(new User("Anna", 19, "anna@anna.com")),
                Arguments.of(new User("Anna-Marry", 19, "anna@anna.com")),
                Arguments.of(new User("Anna Marry", 19, "anna@anna.com")),
                Arguments.of(new User("Anna2025", 19, "anna@anna.com")),
                Arguments.of(new User("A.", 19, "anna@anna.com"))
        );
    }

    static Stream<Arguments> generateInvalidUserName() {
        return Stream.of(
                Arguments.of(new User("", 19, "anna@anna.com")),
                Arguments.of(new User("  ", 19, "anna@anna.com")),
                Arguments.of(new User("anna", 19, "anna@anna.com")),
                Arguments.of(new User("2025Anna", 19, "anna@anna.com")),
                Arguments.of(new User("+Anna", 19, "anna@anna.com")),
                Arguments.of(new User(null, 19, "anna@anna.com"))
        );
    }

    @ParameterizedTest
    @MethodSource("generateValidUserName")
    @DisplayName("Проверка на валидные имена")
    void validateValidName(User user) {
        assertTrue(userValidator.validateUserName(user), "Валидные имена должны пройти проверку");
    }

    @ParameterizedTest
    @MethodSource("generateInvalidUserName")
    @DisplayName("Проверка на НЕвалидные имена")
    void validateInvalidUserName(User user) {
        assertThrows(InvalidUserException.class, ()->userValidator.validateUserName(user),
                "Невалидные имена не должны пройти проверку, должно быть InvalidUserException");
    }

    @Test
    @DisplayName("User null")
    void validateUserNull() {
        assertThrows(NullPointerException.class, ()->userValidator.validateUserName(null),
                "User null вызывет NullPointerException");
    }

    @Test
    @DisplayName("Ошибка проверки имени при выключенной валидации")
    void validateUserNameValidationEnabledOff() {
        userValidator.setValidationEnabled(false);
        assertThrows(InvalidUserException.class, ()->userValidator.validateUserName(new User("Anna", 18, "anna@anna.com")),
                "При выключенной валидации должно быть InvalidUserException");
    }
}
