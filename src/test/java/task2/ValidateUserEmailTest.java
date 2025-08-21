package task2;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ValidateUserEmailTest extends SetUp{
    /*\
    ann@ann.ru
    Позитивные кейсы - true
    "^[A-Za-z0-9+-.-]+@[A-Za-z0-9]+(\\.[A-Za-z0-9]+)*\\.[A-Za-z]{2,}$"
    адрес по всем правилам
    ann@ann.ru
    ANN@ANN.RU
    ann-@ann.ru
    ann1@ann.ru
    ann@ann2025.ru
    ann@ann.test.ru
    ann@ann.test2025.ru

    Негативные кейсы - InvalidUserException
   @ann.ru
   annann.ru
   ann@.ru
   ann@annru
   ann@ann.
   ann@ann.ru1
   ann@ann.te-st.ru
   ann@ann.r
   ""
   " "
   null значение адреса

   null как параметр user - NullPointerException


     */

    static Stream<Arguments> generateInvalidAge() {
        return Stream.of(
                Arguments.of(new User("Anna", 50, "@anna.com")),
                Arguments.of(new User("Anna", 50, "annaanna.com")),
                Arguments.of(new User("Anna", 50, "ann@annru")),
                Arguments.of(new User("Anna", 50, "ann1@.ru")),
                Arguments.of(new User("Anna", 50, "ann@ann2025ru")),
                Arguments.of(new User("Anna", 50, "ann@ann.")),
                Arguments.of(new User("Anna", 50, "ann@ann.ru1")),
                Arguments.of(new User("Anna", 50, "ann@ann..te-st.ru")),
                Arguments.of(new User("Anna", 50, "ann@ann.r")),
                Arguments.of(new User("Anna", 50, " ")),
                Arguments.of(new User("Anna", 50, "")),
                Arguments.of(new User("Anna", 50, null))
        );
    }

    static Stream<Arguments> generateValidAge() {
        return Stream.of(
                Arguments.of(new User("Anna", 50, "anna@anna.com")),
                Arguments.of(new User("Anna", 50, "ANN@ANN.RU")),
                Arguments.of(new User("Anna", 50, "ann-@ann.ru")),
                Arguments.of(new User("Anna", 50, "ann1@ann.ru")),
                Arguments.of(new User("Anna", 50, "ann@ann2025.ru")),
                Arguments.of(new User("Anna", 50, "ann@ann.test.ru")),
                Arguments.of(new User("Anna", 50, "ann@ann.test2025.ru"))
        );
    }

    @ParameterizedTest
    @MethodSource("generateValidAge")
    @DisplayName("Проверка валидного адреса электронной почты")
    void validateValidEmail(User user) {
        assertTrue(userValidator.validateUserEmail(user));
    }

    @ParameterizedTest
    @MethodSource("generateInvalidAge")
    @DisplayName("Проверка НЕвалидного адреса электронной почты")
    void validateInvalidEmail(User user) {
        assertThrows(InvalidUserException.class, ()-> userValidator.validateUserEmail(user),
                "При невалидном адресе электронной почты будет InvalidUserException");
    }

    @Test
    @DisplayName("User null")
    void validateUserNull() {
        assertThrows(NullPointerException.class, ()->userValidator.validateUserEmail(null),
                "User null вызывет NullPointerException");
    }


    @Test
    @DisplayName("Ошибка проверки адреса электронной почты при выключенной валидации")
    void validateUserNameValidationEnabledOff() {
        userValidator.setValidationEnabled(false);
        assertThrows(InvalidUserException.class, ()->userValidator.validateUserEmail(new User("Anna", 18, "anna@anna.com")),
                "При выключенной валидации должно быть InvalidUserException");
    }

}
