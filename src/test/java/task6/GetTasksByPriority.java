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

public class GetTasksByPriority extends SetUp{
    /*
    Позитивные кейсы
    все данные проходят фильтр(все задачи с одним статусом)
    некоторые(задачи с разными статусами)

    угловой - пустой список
    ни один (несуществующий) -100
    0
    фильтрация пустого списка

     */

    static Task<Integer> newTask = new Task<>(1, "new", 1, createDate(2022, 1, 1));
    static Task<Integer> processedTask = new Task<>(2, "process", 2, createDate(2022, 1, 2));
    static Task<Integer> processedTask2 = new Task<>(3, "process", 2, createDate(2022, 1, 6));
    static Task<Integer> processedTask3 = new Task<>(400, "process", 2, createDate(2022, 1, 5));

    private static Stream<Arguments> generateTasksForPositiveCases() {
        return Stream.of(
                Arguments.of(List.of(processedTask, processedTask2, processedTask3),
                        2,
                        List.of(processedTask, processedTask2, processedTask3)),
                Arguments.of(List.of(newTask, processedTask2, processedTask3),
                        1,
                        List.of(newTask))
        );
    }

        private static Stream<Arguments> generateTasksForCornerCases() {
            return Stream.of(
                    Arguments.of(processedTask, -100),
                    Arguments.of(processedTask, 0)
            );
    }

    @ParameterizedTest
    @MethodSource("generateTasksForPositiveCases")
    @DisplayName("Фильтрация с результатами в выдаче")
    void filterWithTasksInResult(List<Task> tasks, int priority, List<Task> expectedFilteredTasksList) {
        tasks.forEach(taskService::addTask);
        List<Task> actualFilteredTasksList = taskService.getTasksByPriority(priority);
        //Размер отфильтрованного списка
        assertEquals(expectedFilteredTasksList.size(), actualFilteredTasksList.size(),
                "Размеры списков должны совпадать");
        //Состав отфильтрованного списка
        assertEquals(expectedFilteredTasksList, actualFilteredTasksList,
                "Составы списков должны совпадать");
    }

    @ParameterizedTest
    @MethodSource("generateTasksForCornerCases")
    @DisplayName("Отсутствие результатов по фильтру")
    void filterWithEmptyResult(Task tasks, int priority) {
        taskService.addTask(tasks);
        List<Task> actualFilteredTasksList = taskService.getTasksByPriority(priority);
        //Нет задач после фильтрации - пустой список
        assertTrue(actualFilteredTasksList.isEmpty(), "В результате фильтрации пустой список");
    }

    @Test
    @DisplayName("Фильтрация пустого списка")
    void filterEmptyList() {
        List<Task> actualFilteredTasksList = taskService.getTasksByPriority(1);
        assertTrue(actualFilteredTasksList.isEmpty(), "В результате фильтрации пустой список");
    }
}
