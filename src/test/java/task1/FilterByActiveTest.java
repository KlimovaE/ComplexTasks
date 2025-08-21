package task1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FilterByActiveTest extends SetUp {
    /*
            кейсы
    все попадают под фильтр
    некоторые
    ни один

    фильтрация пустого списка
     */

    static User ann = new User("Анна", 25, true, "123");
    static User ivan = new User("Иван", 20, false, "1230");
    static User mary = new User("Мария", 35, true, "123");

    private static Stream<Arguments> generateUsersForFilter() {
        return Stream.of(
                Arguments.of(List.of(ann, mary), true, List.of(ann, mary)),
                Arguments.of(List.of(ann, mary, ivan), false, List.of(ivan)),
                Arguments.of(List.of(ann, mary), false, List.of())

        );
    }

    @ParameterizedTest
    @MethodSource("generateUsersForFilter")
    @DisplayName("Фильтрация по активности с разными результатами")
    void filterUserByActive(List<User> users, boolean isActive, List<User> expectedFilteredUsersList) {
        users.forEach(entityManager::addElement);
        List<User> actualFilteredUsersList = entityManager.filterByActive(isActive);
        //Размер списка
        assertEquals(expectedFilteredUsersList.size(), actualFilteredUsersList.size(),
                "Размеры списков должны совпадать");
        //Состав списка
        assertEquals(expectedFilteredUsersList, actualFilteredUsersList,
                "Списки должны совпадать");
    }

    @Test
    @DisplayName("Фильтрация пустого списка")
    void filterEmptyList() {
        assertTrue(entityManager.filterByActive(true).isEmpty(),
                "Результат фильтрации пустого списка- пустой список");
    }
}
