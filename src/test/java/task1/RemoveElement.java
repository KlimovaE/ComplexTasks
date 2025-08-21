package task1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RemoveElement extends SetUp{
    /*
    позитивный кейс
    успешно удалить существующего пользователя (в списке остаются еще пользователи)-> true
    успешно удалить существующего пользователя (в списке не остаются пользователей)-> true

    негативный
    неуспешное удаление несуществующего пользователя -> false
    повторное удаление удаленного пользователя -> false
    удаление из пустого списка -> false

    удаление null пользователя  -> исключение
     */

    User mary = new User("Мария", 35, true, "123");
    User olga = new User("Ольга", 25, true, "1234");

    @Test
    @DisplayName("Успешное удаление существующего пользователя, в списке остаются еще пользователи")
    void removeExistUser() {
        entityManager.addElement(mary);
        entityManager.addElement(olga);
        int expectedListSize = entityManager.getAllElements().size();
        boolean removeResult = entityManager.removeElement(new User("Мария", 35, true, "123"));
        int actualListSize = entityManager.getAllElements().size();
        //Успешное удаление вернет true
        assertTrue(removeResult);
        //Размер списка уменьшился
        assertEquals(expectedListSize-1, actualListSize,
                "Размер списка должен уменьшиться на удаленного пользователя");
        //список не пустой
        assertFalse(entityManager.getAllElements().isEmpty(), "В списке остались пользователи");
        //Пользователь отсутствует в списке
        assertTrue(entityManager.getAllElements().contains(new User("Ольга", 25, true, "1234"))
        , "Неудаленный пользователь есть в списке");
        assertFalse(entityManager.getAllElements().contains(new User("Мария", 35, true, "123")),
                "Удаленный пользователь отсутствует в списке");
    }

    @Test
    @DisplayName("Успешное удаление существующего последнего/единственного пользователя")
    void removeLastOrSingleUser() {
        entityManager.addElement(mary);
        int expectedListSize = entityManager.getAllElements().size();
        boolean removeResult = entityManager.removeElement(new User("Мария", 35, true, "123"));
        int actualListSize = entityManager.getAllElements().size();
        //Успешное удаление вернет true
        assertTrue(removeResult, "Успешное удаление вернет true");
        //Размер списка уменьшился
        assertEquals(expectedListSize -1, actualListSize,
                "Размер списка не должен измениться");
        //список не пустой
        assertTrue(entityManager.getAllElements().isEmpty(), "В списке не осталось пользователей");
        //Пользователь отсутствует в списке
        assertFalse(entityManager.getAllElements().contains(new User("Мария", 35, true, "123")),
                "Удаленный пользователь отсутствует в списке");
    }

    @Test
    @DisplayName("Удаление несуществующего пользователя")
    void removeNotExistUser() {
        entityManager.addElement(mary);
        int expectedListSize = entityManager.getAllElements().size();
        boolean removeResult = entityManager.removeElement(olga);
        int actualListSize = entityManager.getAllElements().size();
        //удаление несуществующего пользователя вернет false
        assertFalse(removeResult, "Удаление несуществующего пользователя вернет false");
        //размер списка не изменился
        assertEquals(expectedListSize, actualListSize, "Размер списка не должен измениться");
        //неудаленный пользователь остался в списке
        assertTrue(entityManager.getAllElements().contains(mary));
        //удаленный пользователь отсутствует в списке
        assertFalse(entityManager.getAllElements().contains(olga));
    }

    @Test
    @DisplayName("Повторное удаление существующего пользователя")
    void dobleRemoveExistUser() {
        entityManager.addElement(mary);
        entityManager.addElement(olga);
        int expectedListSize = entityManager.getAllElements().size();
        entityManager.removeElement(new User("Мария", 35, true, "123"));
        boolean removeResult = entityManager.removeElement(new User("Мария", 35, true, "123"));
        int actualListSize = entityManager.getAllElements().size();
        //Повторное удаление вернет false
        assertFalse(removeResult);
        //Размер списка уменьшился
        assertEquals(expectedListSize-1, actualListSize,
                "Размер списка должен уменьшиться на удаленного пользователя");
        //список не пустой
        assertFalse(entityManager.getAllElements().isEmpty(), "В списке остались пользователи");
        //Пользователь отсутствует в списке
        assertTrue(entityManager.getAllElements().contains(new User("Ольга", 25, true, "1234"))
                , "Неудаленный пользователь есть в списке");
        assertFalse(entityManager.getAllElements().contains(new User("Мария", 35, true, "123")),
                "Удаленный пользователь отсутствует в списке");
    }

    @Test
    @DisplayName("Удаление из пустого списка")
    void removeFromEmptyList() {
        int expectedListSize = entityManager.getAllElements().size();
        boolean removeResult = entityManager.removeElement(olga);
        int actualListSize = entityManager.getAllElements().size();
        //удаление из пустого списка вернет false
        assertFalse(removeResult, "Удаление несуществующего пользователя вернет false");
        //размер списка не изменился
        assertEquals(expectedListSize, actualListSize, "Размер списка не должен измениться");
        //список пустой
        assertTrue(entityManager.getAllElements().isEmpty());
        //удаленный пользователь отсутствует в списке
        assertFalse(entityManager.getAllElements().contains(olga));
    }

    @Test
    @DisplayName("Удаление null пользователя")
    void removeNullUser() {
        entityManager.addElement(mary);
        assertThrows(IllegalArgumentException.class, ()-> entityManager.removeElement(null),
                "Удаление null пользователя вызовет IllegalArgumentException");
    }

    @Test
    @DisplayName("Многопоточное удаление пользователя")
    void removeWithThreads() throws InterruptedException {

        for(int i = 0; i < 1500; i++){
            entityManager.addElement(mary);
        }


        Thread t1 = new Thread(() ->{
            for(int i = 1; i < 500; i++) {
                entityManager.removeElement(mary);
            }
        });

        Thread t2 = new Thread(() ->{
            for(int i = 500; i < 1000; i++) {
                entityManager.removeElement(mary);
            }
        });

        Thread t3 = new Thread(() ->{
            for(int i = 1000; i < 1500; i++) {
                entityManager.removeElement(mary);
            }
        });

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println(entityManager.getAllElements().size());
        assertEquals(1, entityManager.getAllElements().size(),
                "Список должен содержать 1 неудаленного юзера из всех потоков");

    }
}
