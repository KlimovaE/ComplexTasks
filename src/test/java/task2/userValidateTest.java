package task2;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class userValidateTest extends SetUp{
    /*
    Позитивные кейсы true
    Пользователь со всеми валидными данными

    Негативные кейсы - InvalidUserException
    невалидное имя
    невалидный возраст
    невалидные адрес эл. почты

    user null NullPointerException

     */

    static Stream<Arguments> generateInvalidAge() {
        return Stream.of(
                Arguments.of(new User("anna", 50, "anna@anna.com")),
                Arguments.of(new User("Anna", 10, "anna@anna.com")),
                Arguments.of(new User("Anna", 50, "anna@anna")),
                Arguments.of(new User("", 105, "anna@anna.r"))
        );
    }

    @Test
    @DisplayName("Проверка пользователя со всеми валидными данными")
    void validateValidUser() {
        assertTrue(userValidator.userValidate(new User("Anna", 50, "anna@anna.com")),
                "Пользователь с валидными данными должен пройти проверку");
    }

    @ParameterizedTest
    @MethodSource("generateInvalidAge")
    @DisplayName("Проверка пользователя со НЕвалидными данными")
    void validateInvalidUser(User user) {
        assertThrows(InvalidUserException.class, ()-> userValidator.userValidate(user),
                "При любом невалидном значении пользователя должно быть InvalidUserException");
    }

    @Test
    @DisplayName("User null")
    void validateUserNull() {
        assertThrows(NullPointerException.class, ()->userValidator.userValidate(null),
                "User null вызывет NullPointerException");
    }


    @Test
    @DisplayName("Ошибка проверки всех данных  при выключенной валидации")
    void validateUserNameValidationEnabledOff() {
        userValidator.setValidationEnabled(false);
        assertThrows(InvalidUserException.class, ()->userValidator.userValidate(new User("Anna", 50, "anna@anna.com")),
                "При выключенной валидации должно быть InvalidUserException");
    }
}
