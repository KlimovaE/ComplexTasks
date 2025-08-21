package task1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AddElementTest extends SetUp{
    /*
    позитивный
    успешное добавление пользователя в пустой список
    успешное добавление пользователя в список с пользователями


    Угловой
    Добавление дубликата

    Негативный
    Добавление null объекта(исключение)
     */
    User user = new User("Мария", 35, true, "123");
    User user2 = new User("Ольга", 25, true, "1234");

    @Test
    @DisplayName("Успешное добавление пользователя в пустой список")
    void addValidUser() {
        int expectedListSize = entityManager.getAllElements().size();
        entityManager.addElement(user);
        int actualListSize = entityManager.getAllElements().size();
        //Размер списка увеличился
        assertEquals(expectedListSize+1, actualListSize,
                "Размер списка должен увеличиться на добавленного пользователя");
        //Пользователь есть в списке
        assertTrue(entityManager.getAllElements().contains(new User("Мария", 35, true, "123")));
    }

    @Test
    @DisplayName("Успешное добавление пользователя в непустой список")
    void addValidUserToListWithUser() {
        int expectedListSize = entityManager.getAllElements().size();
        entityManager.addElement(user);
        entityManager.addElement(user2);
        int actualListSize = entityManager.getAllElements().size();
        //Размер списка увеличился
        assertEquals(expectedListSize+2, actualListSize,
                "Размер списка должен увеличиться на добавленного пользователя");
        //Пользователь есть в списке
        assertTrue(entityManager.getAllElements().contains(new User("Ольга", 25, true, "1234")));
    }

    @Test
    @DisplayName("Успешное добавление дубликата пользователя")
    void addDuplicateUser() {
        int expectedListSize = entityManager.getAllElements().size();
        entityManager.addElement(user);
        entityManager.addElement(user);
        int actualListSize = entityManager.getAllElements().size();
        //Размер списка увеличился
        assertEquals(expectedListSize+2, actualListSize,
                "Размер списка должен увеличиться на 2: новый  и дубликат пользователя");
    }

    @Test
    @DisplayName("Неуспешное добавлнеие null пользователя")
    void addNullUser() {
        assertThrows(IllegalArgumentException.class, ()->entityManager.addElement(null),
        "Добавление null пользователя вызовет IllegalArgumentException");

    }

    @Test
    @DisplayName("Многопоточное добавление пользователя")
    void addWithThreads() throws InterruptedException {
        Thread t1 = new Thread(() ->{
            for(int i = 0; i < 500; i++) {
                entityManager.addElement(user);
            }
        });

        Thread t2 = new Thread(() ->{
            for(int i = 0; i < 500; i++) {
                entityManager.addElement(user);
            }
        });

        Thread t3 = new Thread(() ->{
            for(int i = 0; i < 500; i++) {
                entityManager.addElement(user);
            }
        });

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println(entityManager.getAllElements().size());
        assertEquals(3*500, entityManager.getAllElements().size(),
                "Список должен содержать количество пользователей добавленных из всех потоков");

    }
}
