package task1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class FilterByNameTest extends SetUp{
    /*
    кейсы
    все попадают под фильтр
    некоторые
    ни один

    фильтрация пустого списка
    null - пустой список
     */

    static User ann = new User("Анна", 25, true, "123");
    static User ivan = new User("Иван", 20, true, "1230");
    static User mary = new User("Мария", 35, true, "123");
    static User nikita = new User("Никита", 26, true, "123");
    static User olga1 = new User("Ольга", 25, true, "1234");
    static User olga2 = new User("Ольга", 24, true, "123455");

    private static Stream<Arguments> generateValidUsersForFilter() {
        return Stream.of(
                Arguments.of(List.of(olga1, olga2), "Ольга", List.of(olga1, olga2)),
                Arguments.of(List.of(olga1, olga2, ivan), "Иван", List.of(ivan)),
                Arguments.of(List.of(olga1, olga2, ivan), "Мария", List.of()),
                Arguments.of(List.of(), "Иван", List.of())
        );
    }

    @ParameterizedTest
    @MethodSource("generateValidUsersForFilter")
    @DisplayName("Разные результаты фильтра")
    void filterUsersByName(List<User> users, String name, List<User> expectedFilteredUsers) {
        users.forEach(entityManager::addElement);
        List<User> actualFilteredUsers = entityManager.filterByName(name);
        //размер отфильтрованного списка
        assertEquals(expectedFilteredUsers.size(), actualFilteredUsers.size(),
                "Размеры списков должны быть равны");
        //содержание отфильтрованного списка
        assertEquals(expectedFilteredUsers, actualFilteredUsers,
                "Списки должны быть равны");
    }

    @Test
    @DisplayName("Фильтрация пустого списка")
    void filterEmptyList()
    {
        assertTrue(entityManager.filterByName("Анна").isEmpty(),
                "Результатом фильтрации пустого списка будет пустой список");
    }

    @Test
    @DisplayName("Фильтрация по null имени")
    void filterWithNullName() {
        entityManager.addElement(ann);
        assertTrue(entityManager.filterByName(null).isEmpty(),
                "Результатом фильтрации по null имени будет пустой список");
    }

}
