package task1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class GetAllElementsTest extends SetUp{
    /*
    Позитивный
    получение списка из нескольких пользователей

    Угловой
    Получение пользователей из списка с 1 пользователя
    Получение пользователей из пустого списка

    Неизменяемость полученного списка(получить список пользователей + добавит/удалить)
     */

    static User mary = new User("Мария", 35, true, "123");
    static User olga = new User("Ольга", 25, true, "1234");
    static User anna = new User("Анна", 20, false, "3456");

    private static Stream<Arguments> generateUsersForList() {
        return Stream.of(
                Arguments.of(List.of(anna, olga, mary), List.of(anna, olga, mary)),
                Arguments.of(List.of(olga), List.of(olga)),
                Arguments.of(List.of(), List.of())
        );
    }

    @ParameterizedTest
    @MethodSource("generateUsersForList")
    @DisplayName("Получение списка пользователей")
    void getAllUsersFromList(List<User> users, List<User> expectedUsersList) {
        users.forEach(entityManager::addElement);
        List<User> actualUsersList = entityManager.getAllElements();
        //Сравнить размеры списков
        assertEquals(expectedUsersList.size(), actualUsersList.size(), "Размеры списков должны совпадать");
        //Сравнить содержание списков
        assertEquals(expectedUsersList, actualUsersList, "Содержание списков должно совпадать");
    }

    @Test
    @DisplayName("Неизменяемость полученного списка пользователей")
    void addUserToListAllUser() {
        entityManager.addElement(olga);
        List<User> actualUsersList = entityManager.getAllElements();
        assertThrows(UnsupportedOperationException.class, ()->actualUsersList.add(mary),
                "Изменение полученного списка вызовет UnsupportedOperationException");

    }
}
