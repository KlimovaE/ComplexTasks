package task6;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static task6.Task.createDate;

public class RemoveTaskTest extends SetUp{
    /*
    Позитивные кейсы
    успешное удаление существующей задачи

    Негативный кейс
    удаление несуществующей задачи
    повторное удаление удаленной задачи
    удаление из пустого списка

    удаление с null id
     */

    static Task<Integer> newTask = new Task<>(1, "new", 1, createDate(2022, 1, 1));
    static Task<Integer> processedTask = new Task<>(2, "process", 1, createDate(2022, 1, 2));
    static Task<Integer> processedTask2 = new Task<>(3, "process", 2, createDate(2022, 1, 6));
    static Task<Integer> processedTask3 = new Task<>(400, "process", 3, createDate(2022, 1, 5));

    private static Stream<Arguments> taskForRemoving() {
        return Stream.of(
                Arguments.of(List.of(newTask, processedTask))
        );
    }

    @ParameterizedTest
    @MethodSource("taskForRemoving")
    @DisplayName("Успешное удаление существующей задачи")
    void removeExistTask(List<Task<Integer>> tasks) {
        tasks.forEach(taskService::addTask);
        int initialListSize = taskService.getTasks().size();
        taskService.removeTask(newTask.getId());
        int actualListSize = taskService.getTasks().size();
        //Размер списка уменьшился на удаленную задачу
        assertEquals(initialListSize - 1, actualListSize,
                "После удаления список задач должен уменьшиться на удаленную задачу");
        //В списке нет удаленной задачи
        assertFalse(taskService.getTasks().contains(newTask), "После удаления в списке нет удаленной задачи");
    }

    @ParameterizedTest
    @MethodSource("taskForRemoving")
    @DisplayName("Удаление несуществующей задачи")
    void removeNotExistTask(List<Task<Integer>> tasks) {
        tasks.forEach(taskService::addTask);
        int initialListSize = taskService.getTasks().size();
        taskService.removeTask(newTask.getId()+100500);
        int actualListSize = taskService.getTasks().size();
        //Размер списка уменьшился на удаленную задачу
        assertEquals(initialListSize, actualListSize,
                "После удаления несуществующей задачи размер списка не меняется");
    }

    @ParameterizedTest
    @MethodSource("taskForRemoving")
    @DisplayName("Повторное удаление удаленной задачи")
    void removeDeletedTask(List<Task<Integer>> tasks) {
        tasks.forEach(taskService::addTask);
        int initialListSize = taskService.getTasks().size();
        taskService.removeTask(newTask.getId());
        taskService.removeTask(newTask.getId());
        int actualListSize = taskService.getTasks().size();
        //Размер списка уменьшился на удаленную задачу
        assertEquals(initialListSize - 1, actualListSize,
                "Список задач должен уменьшиться на удаленную задачу только 1 раз");
        //В списке нет удаленной задачи
        assertFalse(taskService.getTasks().contains(newTask), "Удаленной задачи нет в списке");
    }
    @Test
    @DisplayName("Удаление задачи из пустого списка")
    void removeTaskFromEmptyList() {
        boolean isInitialListEmpty = taskService.getTasks().isEmpty();
        taskService.removeTask(processedTask);
        boolean isActualListEmpty = taskService.getTasks().isEmpty();
        assertEquals(isActualListEmpty, isActualListEmpty,
                "Пустой список после удаления должен оставаться пустым");
    }

    @Test
    @DisplayName("Удаление null задачи")
    void removeNullTask() {
        //taskService.addTask(newTask);
        assertThrows(NullPointerException.class, ()->taskService.removeTask(null));
    }

    @Test
    @DisplayName("Удаление в многопоточном режиме")
    void threadRemoveTasks() throws InterruptedException {
        //taskService.addTask(processedTask3);
        for(int i = 0; i <= 30; i++) {
            taskService.addTask(new Task<>(i, "new", 3, createDate(2025, 1,1)));
        }

        Thread t1 = new Thread(()-> {
            for (int i = 1; i <= 10; i ++){
                taskService.removeTask(i);
            };
        });

        Thread t2 = new Thread(()-> {
            for (int i = 11; i <= 20; i ++) {
                taskService.removeTask(i);
            };
        });

        Thread t3 = new Thread(()-> {
            for (int i = 21; i <= 30; i ++){
                taskService.removeTask(i);
            };
        });

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println(taskService.getTasks().size());
        assertEquals(1, taskService.getTasks().size());
        assertTrue(taskService.getTasks().contains(new Task<>(0, "new", 3, createDate(2025, 1,1))));

    }

}
