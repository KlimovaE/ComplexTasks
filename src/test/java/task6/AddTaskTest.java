package task6;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import task6.SetUp;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static task6.Task.createDate;

public class AddTaskTest extends SetUp {
    /*
    Позитивные кейсы
    добавление в пустой список
    добавление задачи с уникальным айди:
    int
    long
    String


    Добавление в непустой список

    Негативный кейс
    добавление кейса с дубликатом айди

    Обработка null полей задачи
     */
static Task<Integer> newTask = new Task<>(1, "new", 1, createDate(2022, 1, 1));
static Task<Integer> newTaskDuplicate = new Task<>(1, "canceled", 2, createDate(2022, 1, 2));
static Task<Integer> newTask2 = new Task<>(2, "new", 1, createDate(2022, 1, 1));
static Task<Long> inProcessTask = new Task<>(2L, "inProcess", 2, createDate(2022, 1, 1));
static Task<String> canceledTask = new Task<>("ID-1", "canceled", 1, createDate(2022, 1, 1));


    private static Stream<Arguments> generateValidTasks() {
        return Stream.of(
                Arguments.of(newTask),
                Arguments.of(inProcessTask),
                Arguments.of(canceledTask)
        );
    }

    private static Stream<Arguments>generateTaskDifferentTypes() {
        return Stream.of(
                Arguments.of(List.of(newTask, inProcessTask, canceledTask),
                        List.of(newTask, inProcessTask, canceledTask))

        );


    }
    private static Stream<Arguments> generateInvalidTask() {
        return Stream.of(
                Arguments.of(new Task<>(null, "new", 1, createDate(2022, 1, 1))),
                Arguments.of(new Task<>(1, null, 1, createDate(2022, 1, 1))),
                Arguments.of(new Task<>(1, null, 1, null))
        );
    }

    @ParameterizedTest
    @MethodSource("generateValidTasks")
    @DisplayName("Добавление первых задач разного типа в пустой список")
    void addValidTaskWithDifferentTypeId(Task<?> task) {
        int initialListSize = taskService.getTasks().size();
        taskService.addTask(task);
        int actualListSize = taskService.getTasks().size();
        //Увеличился размер списка задач
        assertTrue(initialListSize+1 == actualListSize,
                "Размер списка задач должен увеличиться на добавленную задачу");
        //В списке должна содержаться добавленная задача
        assertTrue(taskService.getTasks().contains(task), "в список должна была добавиться задача " + task);
    }

    @ParameterizedTest
    @MethodSource("generateTaskDifferentTypes")
    @DisplayName("Добавление в один список задач с id разного типа")
    void addTasksDifferentTypeToOneList(List<Task<?>> tasks, List<Task<?>> expectedTasksList) {
        int initialListSize = taskService.getTasks().size();
        tasks.forEach(taskService::addTask);
        int actualListSize = taskService.getTasks().size();
        assertTrue(initialListSize+3 == actualListSize,
                "Размер списка задач должен увеличиться на количество добавленных задач");
        assertEquals(expectedTasksList, taskService.getTasks(), "Списки с задачами должны быть одинаковыми");
    }

    @Test
    @DisplayName("Добавление задачи в непустой список")
    void addTaskToListIsNotEmpty() {
        int initialListSize = taskService.getTasks().size();
        taskService.addTask(newTask);
        taskService.addTask(newTask2);
        taskService.addTask(canceledTask);
        int actualListSize = taskService.getTasks().size();
        assertTrue(initialListSize+3 == actualListSize,
                "Размер списка задач должен увеличиться на количество добавленных задач");
        assertEquals(List.of(newTask, newTask2, canceledTask), taskService.getTasks(),
                "В списке должны быть все добавленные задачи");

    }

    @Test
    @DisplayName("Добавление задачи с дубликатом id")
    void addTaskDuplicateId() {
        int initialListSize = taskService.getTasks().size();
        taskService.addTask(newTask);
        taskService.addTask(newTaskDuplicate);
        int actualListSize = taskService.getTasks().size();
        assertTrue(initialListSize+1 == actualListSize,
                "Размер списка задач должен увеличиться на количество добавленных задач");
        assertFalse(taskService.getTasks().contains(newTaskDuplicate),
                "В списке не должно быть задачи с дубликатом id");

    }

    @ParameterizedTest
    @MethodSource("generateInvalidTask")
    @DisplayName("Добавление задачи с null-полем")
    void addInvalidTask(Task<?> task) {
        assertThrows(IllegalArgumentException.class, () -> taskService.addTask(task),
                "Добавление задачи с null полем должно вызвать IllegalArgumentException");
    }

    @Test
    @DisplayName("Добавление null-задачи")
    void addNullTask() {
        assertThrows(NullPointerException.class, () ->taskService.addTask(null),
                "Добавление null задачи должно вызвать NullPointerException");
    }

}
