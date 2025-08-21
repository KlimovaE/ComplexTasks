package task1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FilterByAgeTest extends SetUp{
    /*
        кейсы
    все попадают под фильтр
    некоторые
    ни один
    min=max

    граничные значения
    фильтр 20-25
    в фильтре 20, 21, 24, 25
    вне фильтра 19, 26

    фильтрация пустого списка

     */

    static User ann = new User("Анна", 25, true, "123");
    static User ivan = new User("Иван", 20, true, "1230");
    static User mary = new User("Мария", 26, true, "123");
    static User nikita = new User("Никита", 21, true, "123");
    static User olga = new User("Ольга", 24, true, "1234");
    static User petr = new User("Петр", 19, true, "123455");
    static User alex = new User("Адексей", 35, false, "1234550");
    static User oleg = new User("Олег", 29, false, "1234550");

    private static Stream<Arguments> generateUsersForBorderCases() {
        return Stream.of(
                Arguments.of(List.of(ann, ivan, mary, nikita, olga, petr), 20, 25,
                List.of(ann, ivan, nikita, olga)),
                Arguments.of(List.of(ann, ivan, mary, nikita, olga), 0, 19,
                        List.of()),
                Arguments.of(List.of(ann, ivan, nikita, olga, petr), 26, 100,
                        List.of())
        );
    }

    private static Stream<Arguments> generateValidUsersForFilter() {
        return Stream.of(
                Arguments.of(List.of(ivan,petr, nikita), 18, 22,
                        List.of(ivan,petr, nikita)),
                Arguments.of(List.of(ivan,petr, nikita), 18, 22,
                        List.of(ivan,petr, nikita)),
                Arguments.of(List.of(ivan,petr, nikita, oleg), 28, 30,
                        List.of(oleg)),
                Arguments.of(List.of(ivan,petr, nikita, alex), 35, 35, List.of(alex))
        );
    }

    @ParameterizedTest
    @MethodSource("generateValidUsersForFilter")
    @DisplayName("Различные результаты фильтра")
    void filterUserByAge(List<User> users, int minAge, int maxAge, List<User> expectedFilteredUsersList) {
        users.forEach(entityManager::addElement);
        List<User> actualFilteredUsersList = entityManager.filterByAge(minAge, maxAge);
        //Размер списка
        assertEquals(expectedFilteredUsersList.size(), actualFilteredUsersList.size(),
                "Размеры списков должны совпадать");
        //Состав списка
        assertEquals(expectedFilteredUsersList, actualFilteredUsersList,
                "Списки должны быть равны");
    }

    @ParameterizedTest
    @MethodSource("generateUsersForBorderCases")
    @DisplayName("Фильтрация по граничным значениям")
    void filterUserByBorderAge(List<User> users, int minAge, int maxAge, List<User> expectedFilteredUsersList) {
        users.forEach(entityManager::addElement);
        List<User> actualFilteredUsersList = entityManager.filterByAge(minAge, maxAge);
        //Размер списка
        assertEquals(expectedFilteredUsersList.size(), actualFilteredUsersList.size(),
                "Размеры списков должны совпадать");
        //Состав списка
        assertEquals(expectedFilteredUsersList, actualFilteredUsersList,
                "Списки должны быть равны");
    }

    @Test
    @DisplayName("Фильтрация пустого списка")
    void filterEmptyList() {
        assertTrue(entityManager.filterByAge(20, 30).isEmpty(),
                "Результат фильтрации пустого списка- пустой список");
    }
}
