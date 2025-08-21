package task3;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GetAverageSubjectGrade extends SetUp {
    /*
    Позитивные кейсы
    несколько оценок одного типа
    несколько оценок разного типа
    одна оценка

    Негативные
    несуществующий предмет - 0.0
    предмет null - 0.0
    пустой список - 0.0




     */
    static List<StudentGrade> generateValidGrades() {
        return List.of(
                new StudentGrade<>("Ivanov", "Math", 4),
                new StudentGrade<>("Ivanov", "Math", 5),
                new StudentGrade<>("Ivanov", "Math", 3),
                new StudentGrade<>("Ivanov", "Math", 4),
                new StudentGrade<>("Ivanov", "Bio", 2),
                new StudentGrade<>("Ivanov", "Geo", 2)
        );
    }

    static List<StudentGrade> generateValidGradesForSingleSubject() {
        return List.of(
                new StudentGrade<>("Ivanov", "Math", 4),
                new StudentGrade<>("Ivanov", "Math", 5),
                new StudentGrade<>("Ivanov", "Math", 3),
                new StudentGrade<>("Ivanov", "Math", 4)

        );
    }

    static Stream<Arguments> SingleTypeGrades() {
        return Stream.of(
                Arguments.of(generateValidGrades(), "Math", 4.0),
                Arguments.of(generateValidGrades(), "Bio", 2.0)

        );
    }

    static Stream<Arguments> SingleSubjectGrades() {
        return Stream.of(
                Arguments.of(generateValidGradesForSingleSubject(), "Math", 4.0)

        );
    }

        static Stream<Arguments> gradesForNotExistOrNullSubject() {
            return Stream.of(
                    Arguments.of(generateValidGrades(), "Physics", 0.0),
                    Arguments.of(generateValidGrades(), null, 0.0)
            );

    }

    @ParameterizedTest
    @MethodSource("SingleTypeGrades")
    @DisplayName("Предмет с несколькими оценками одного типа")
    void getAverageSubjectSingleTypeGrade(List<StudentGrade> studentGrades, String subject, double expectedGrade) {
        studentGrades.forEach(gradeService:: addGrade);
        double actualGrade = gradeService.getAverageSubjectGrade(subject);
        assertEquals(expectedGrade, actualGrade,0.001, "Средняя оценка рассчитана неверно");
    }

    @Test
    @DisplayName("Предмет с оценками разного типа")
    void getAverageSubjectDifferentTypeGrade() {
        gradeService.addGrade(new StudentGrade<>("Ivanov", "Math", 4));
        gradeService.addGrade(new StudentGrade<>("Ivanov", "Math", 4.5));
        gradeService.addGrade(new StudentGrade<>("Ivanov", "Math", 4L));
        gradeService.addGrade(new StudentGrade<>("Ivanov", "Math", 4.5f));//17/4
        double actualGrade = gradeService.getAverageSubjectGrade("Math");
        double expectedGrade = (4 + 4.5 + 4L + 4.5f)/4;
        assertEquals(expectedGrade, actualGrade, 0.001,
                "Средняя оценка для разных типов рассчитана неверно");
    }

    @ParameterizedTest
    @MethodSource("SingleSubjectGrades")
    @DisplayName("В списке оценки только для одного предмета")
    void getAverageGradeForSingleSubject(List<StudentGrade> studentGrades, String subject, double expectedGrade) {
        studentGrades.forEach(gradeService:: addGrade);
        double actualGrade = gradeService.getAverageSubjectGrade(subject);
        assertEquals(expectedGrade, actualGrade,0.001, "Средняя оценка рассчитана неверно");
    }

    @ParameterizedTest
    @MethodSource("gradesForNotExistOrNullSubject")
    @DisplayName("У предмета нет оценок")
    void getAverageNotExistSubject(List<StudentGrade> studentGrades, String subject, double expectedGrade) {
        studentGrades.forEach(gradeService:: addGrade);
        double actualGrade = gradeService.getAverageSubjectGrade(subject);
        assertEquals(expectedGrade, actualGrade, 0.001,
                "Для предмета у которого нет оценок или значение предмета null результат должен быть 0.0");
    }

    @Test
    @DisplayName("Средняя оценка для пустого списка")
    void getAverageGradeForEmptyList() {
        double actualGrade = gradeService.getAverageSubjectGrade("Math");
        assertEquals(0.0, actualGrade, 0.001, "Для пустого списка результат должен быть 0.0");
    }


}
