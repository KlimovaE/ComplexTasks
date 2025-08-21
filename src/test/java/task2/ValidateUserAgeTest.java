package task2;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ValidateUserAgeTest extends SetUp {
    //Возраст должен быть в пределах от 18 до 100 лет
    /*
    Позитивные кейсы true
    18
    19
    99
    100


    Негативные
    17
    101
    0
    -19
     */

    static Stream<Arguments> generateValidAge() {
        return Stream.of(
                Arguments.of(new User("Anna", 18, "anna@anna.com")),
                Arguments.of(new User("Anna", 19, "anna@anna.com")),
                Arguments.of(new User("Anna", 99, "anna@anna.com")),
                Arguments.of(new User("Anna", 100, "anna@anna.com"))
        );
    }

    static Stream<Arguments> generateInvalidAge() {
        return Stream.of(
                Arguments.of(new User("Anna", 17, "anna@anna.com")),
                Arguments.of(new User("Anna", 101, "anna@anna.com")),
                Arguments.of(new User("Anna", 0, "anna@anna.com")),
                Arguments.of(new User("Anna", -19, "anna@anna.com"))
        );
    }

    @ParameterizedTest
    @MethodSource("generateValidAge")
    @DisplayName("Проверка валидного возраста")
    void validateValidAge(User user) {
        assertTrue(userValidator.validateUserAge(user));
    }

    @ParameterizedTest
    @MethodSource("generateInvalidAge")
    @DisplayName("Проверка Невалидного возраста")
    void validateInvalidAge(User user) {
        assertThrows(InvalidUserException.class, ()->userValidator.validateUserAge(user),
                "При  невалидном возрасте должно быть InvalidUserException");
    }


    @Test
    @DisplayName("User null")
    void validateUserNull() {
        assertThrows(NullPointerException.class, ()->userValidator.validateUserAge(null),
                "User null вызывет NullPointerException");
    }

    @Test
    @DisplayName("Ошибка проверки возраста при выключенной валидации")
    void validateUserNameValidationEnabledOff() {
        userValidator.setValidationEnabled(false);
        assertThrows(InvalidUserException.class, ()->userValidator.validateUserAge(new User("Anna", 18, "anna@anna.com")),
                "При выключенной валидации должно быть InvalidUserException");
    }
}
