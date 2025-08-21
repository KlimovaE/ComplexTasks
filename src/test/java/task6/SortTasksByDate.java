package task6;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static task6.Task.createDate;

public class SortTasksByDate extends SetUp{
    /*
   В списке одна задача -> одна задача
   В списке несколько задач, но с одинаковой датой -> в порядке добавления
   В списке несколько задач с разными датами

   Пустой список -> пустой список

     */

    static Task<Integer> newTask = new Task<>(1, "new", 1, createDate(2022, 1, 1));
    static Task<Integer> processedTask = new Task<>(2, "process", 2, createDate(2022, 1, 3));
    static Task<Integer> processedTask2 = new Task<>(3, "process", 2, createDate(2022, 1, 5));
    static Task<Integer> processedTask3 = new Task<>(400, "process", 2, createDate(2022, 1, 5));

    private static Stream<Arguments> generateTasksForOldFirst() {
        return Stream.of(
                Arguments.of(List.of(newTask), List.of(newTask)),
                Arguments.of(List.of(newTask, processedTask3, processedTask2, processedTask),
                        List.of(newTask, processedTask, processedTask3, processedTask2)),
                Arguments.of(List.of(newTask, processedTask2, processedTask),
                        List.of(newTask, processedTask, processedTask2))
        );
    }

    private static Stream<Arguments> generateTasksForNewFirst() {
        return Stream.of(
                Arguments.of(List.of(newTask), List.of(newTask)),
                Arguments.of(List.of(newTask, processedTask3, processedTask2, processedTask),
                        List.of(processedTask3, processedTask2, processedTask, newTask)),
                Arguments.of(List.of(newTask, processedTask2, processedTask),
                        List.of(processedTask2, processedTask, newTask))
        );
    }

    @ParameterizedTest
    @MethodSource("generateTasksForOldFirst")
    @DisplayName("Сортировка по дате: в начале старые задачи")
    void SortTaskOldDateFirst(List <Task> tasks, List<Task> expectedOrderTasksList){
        tasks.forEach(taskService::addTask);
        List<Task> actualOrderTaskList = taskService.sortTasksByDateOldFirst();
        assertEquals(expectedOrderTasksList, actualOrderTaskList,
                "Списки должны совпадать");
    }

    @ParameterizedTest
    @MethodSource("generateTasksForNewFirst")
    @DisplayName("Сортировка по дате: в начале новые задачи")
    void SortTaskNewDateFirst(List <Task> tasks, List<Task> expectedOrderTasksList){
        tasks.forEach(taskService::addTask);
        List<Task> actualOrderTaskList = taskService.sortTasksByDateNewFirst();
        assertEquals(expectedOrderTasksList, actualOrderTaskList,
                "Списки должны совпадать");
    }

    @Test
    @DisplayName("Сортировка пустого списка")
    void sortEmptyList() {
        List<Task> actualOrderTaskListNewFirst = taskService.sortTasksByDateNewFirst();
        List<Task> actualOrderTaskListOldFirst = taskService.sortTasksByDateOldFirst();
        assertTrue(actualOrderTaskListOldFirst.isEmpty(), "В результате сортировки пустого списка получаем пустой список");
        assertTrue(actualOrderTaskListNewFirst.isEmpty(), "В результате сортировки пустого списка получаем пустой список");
    }

}
