package task3;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class AddGradeTest extends SetUp{
    /*
    Позитивный сценарий
    добавление студента с положительной оценкой разных типов

    Отрицательные кейсы - InvalidGradeException
    оценка меньше 0
    поля объекта null

    вместо объекта передаетcя null - NullPointerException
     */

    static Stream<Arguments> generateValidGrades() {
        return Stream.of(
                Arguments.of(new StudentGrade<>("Ivanov", "Math", 4)),
                Arguments.of(new StudentGrade<>("Ivanov", "Math", 4.5)),
                Arguments.of(new StudentGrade<>("Ivanov", "Math", 3.2f)),
                Arguments.of(new StudentGrade<>("Ivanov", "Math", 5L))
        );
    }

    static Stream<Arguments> generateInvalidGrades() {
        return Stream.of(
                Arguments.of(new StudentGrade<>("Ivanov", "Math", 0)),
                Arguments.of(new StudentGrade<>("Ivanov", "Math", -1)),
                Arguments.of(new StudentGrade<>("Ivanov", "Math", -0.1)),
                Arguments.of(new StudentGrade<>("Ivanov", "Math", -0.1f)),
                Arguments.of(new StudentGrade<>("Ivanov", "Math", -1L))
        );
    }

    static Stream<Arguments> generateInvaliStudentGrades() {
        return Stream.of(
                Arguments.of(new StudentGrade<>(null, "Math", 4)),
                Arguments.of(new StudentGrade<>("Ivanov", null, 4.5)),
                Arguments.of(new StudentGrade<>("Ivanov", "Math", null)),
                Arguments.of(new StudentGrade<>("", "Math", 5L)),
                Arguments.of(new StudentGrade<>("   ", "Math", 5L)),
                Arguments.of(new StudentGrade<>("Ivanov", "", 4.5)),
                Arguments.of(new StudentGrade<>("Ivanov", "   ", 4.5))
        );
    }

    @ParameterizedTest
    @MethodSource("generateValidGrades")
    @DisplayName("Добавление оценок разного типа")
    void addDifferentGradeTypes(StudentGrade studentGrade) {
        int initialListSize = gradeService.getListSize();
        gradeService.addGrade(studentGrade);
        int actualListSize = gradeService.getListSize();
        assertEquals(initialListSize+1, actualListSize, "Размер списка должен увеличиться на 1 объект");
        assertDoesNotThrow(()->gradeService.addGrade(studentGrade),"При добавлениие валидной оценки не должно быть исключения");

    }

    @ParameterizedTest
    @MethodSource("generateInvalidGrades")
    @DisplayName("Добавление отрицательных оценок разного типа")
    void addNegativeGradeDifferentTypes(StudentGrade studentGrade) {
    assertThrows(InvalidGradeException.class, ()->gradeService.addGrade(studentGrade),
            "При добавлении отрицательной оценки должно случиться InvalidGradeException");

    }

    @ParameterizedTest
    @MethodSource("generateInvaliStudentGrades")
    @DisplayName("Поле объекта пустое или null")
    void addNullOrEmptyStudentData(StudentGrade studentGrade) {
        assertThrows(InvalidGradeException.class, ()->gradeService.addGrade(studentGrade),
                "При пустом или null поле должно случиться InvalidGradeException");
    }

    @Test
    @DisplayName("Объект null")
    void addNullStudentGrade() {
        assertThrows(NullPointerException.class, () -> gradeService.addGrade(null),
                "При передаче в метод null-объекта должно случиться NullPointerException");
    }


    @Test
    @DisplayName("Многопоточное добавление оценки")
    void addWithThread() throws InterruptedException {

        Runnable addStudentGrades = () ->{
            for(int i = 0; i <100; i++) {
                gradeService.addGrade(new StudentGrade<>("Ivanov", "Math", 4));
            };
        };

        Thread t1 = new Thread(addStudentGrades);
        Thread t2 = new Thread(addStudentGrades);
        Thread t3 = new Thread(addStudentGrades);

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println(gradeService.getListSize());
        assertEquals(3*100, gradeService.getListSize(), "Ошибка многопоточного добавления оценки");
    }
 }
