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

public class GetTasksByStatusTest extends SetUp{
    /*
    Позитивные кейсы
    все данные проходят фильтр(все задачи с одним статусом)
    некоторые(задачи с разными статусами)

    угловой - пустой список
    ни один (несуществующий)
    пустой статус
    null

    Регистронезависимость
     */

    static Task<Integer> newTask = new Task<>(1, "new", 1, createDate(2022, 1, 1));
    static Task<Integer> processedTask = new Task<>(2, "process", 1, createDate(2022, 1, 2));
    static Task<Integer> processedTask2 = new Task<>(3, "process", 2, createDate(2022, 1, 6));
    static Task<Integer> processedTask3 = new Task<>(400, "process", 3, createDate(2022, 1, 5));

    private static Stream<Arguments> generateTasksForPositiveCases() {
        return Stream.of(
                Arguments.of(List.of(processedTask, processedTask2, processedTask3),
                        "process",
                        List.of(processedTask, processedTask2, processedTask3)),
                Arguments.of(List.of(newTask, processedTask2, processedTask),
                        "process",
                        List.of(processedTask2, processedTask))
        );
    }
    private static Stream<Arguments> generateTasksForCornerCases() {
        return Stream.of(
                Arguments.of(List.of(newTask, processedTask), "open"),
                Arguments.of(List.of(newTask, processedTask), null),
                Arguments.of(List.of(newTask, processedTask), ""),
                Arguments.of(List.of(newTask, processedTask), "  ")
        );
    }

    @ParameterizedTest
    @MethodSource("generateTasksForPositiveCases")
    @DisplayName("Фильтрация с получение списка задач")
    void fitrateWithoutEmptyList(List <Task<?>> tasks, String status, List <Task<?>> expectedfilterList) {
        tasks.forEach(taskService:: addTask);
        List <Task<?>> actualFilterList = taskService.getTasksByStatus(status);
        //размер отфильтрованного списка
        assertEquals(expectedfilterList.size(), actualFilterList.size(),
        "Размер списков должен совпадать");
        //содержание списка
        assertEquals(expectedfilterList, actualFilterList, "Списки задач должны совпадать");
    }

    @ParameterizedTest
    @MethodSource("generateTasksForCornerCases")
    @DisplayName("Фильтрация с несуществующим или null статусом")
    void fitrateWithEmptyList(List <Task<?>> tasks, String status) {
        tasks.forEach(taskService:: addTask);
        List <Task<?>> actualFilterList = taskService.getTasksByStatus(status);
        assertTrue(actualFilterList.isEmpty(), "Отфильтрованный список должен быть пустым");
    }

    @Test
    @DisplayName("Проверка на регистронезависимость")
    void fitrateWithDifferentRegister() {
        taskService.addTask(newTask);
        List<Task<?>> lowRegister = taskService.getTasksByStatus("new");
        List<Task<?>> highRegister = taskService.getTasksByStatus("New");
        assertEquals(lowRegister, highRegister, "Списки с первой заглавной буквой и строчной в статусе - должны совпадать");


    }

}
