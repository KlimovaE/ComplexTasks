package task4;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class CalculateAverageRatingTest extends SetUp{
    /*
    Посчитать среднюю оценку разных типов
    Посчитать среднюю оценку фильма с одной оценкой
    Посчитать среднюю оценку фильма с несколькими
    у фильма нет оценок


    NPE
    добавление оценки к null фильму

     */

    Movie testMovie = new Movie("Терминатор", 1990, "боевик");

    static Stream<Arguments> generateRateDifferentTypes() {
        return Stream.of(
                Arguments.of(List.of(5,7,9), 7.0),
                Arguments.of(List.of(8.5,9.5,7.5), 8.5),
                Arguments.of(List.of(4.2f, 6.8f, 5.5f), 5.5),
                Arguments.of(List.of(10L, 8L, 6L), 8.0),
                Arguments.of(List.of(5, 7.5, 8L, 6.2f), 6.675)

        );
    }

    private static Stream<Arguments>generateNullOrEmptyRate() {
        return Stream.of(
                Arguments.of(List.of(), 0.0),
                Arguments.of(null, 0.0)
        );

    }

    @ParameterizedTest
    @MethodSource("generateRateDifferentTypes")
    @DisplayName("Расчет средней оценки для разных числовых типов")
    void calculateAverageRatingDifferentTypes(List<Number> ratings, double expectedAverageRating) {
        for(Number rating:ratings) {
            movieService.addRating(testMovie, rating);
        }

        double actualAverageRating = movieService.calculateAverageRating(testMovie);
        assertEquals(expectedAverageRating, actualAverageRating, 0.001, "Средняя оценка тестирования разных типов рассчитана некорректно");
    }

    @Test
    @DisplayName("Расчет средней оценки для фильма с одной оценкой")
    void calculateAverageRatingForSingleRate() {
        movieService.addRating(testMovie, 5);
        double actualAverageRating = movieService.calculateAverageRating(testMovie);
        assertEquals(5.0, actualAverageRating, "Неверно расчитана средняя оценка для фильма с одной оценкой");
    }

    @Test
    @DisplayName("Расчет средней оценки для фильма с несколькими оценками")
    void calculateAverageRatingForMultiRate() {
        movieService.addRating(testMovie, 5);
        movieService.addRating(testMovie, 3);
        double actualAverageRating = movieService.calculateAverageRating(testMovie);
        assertEquals(4.0, actualAverageRating, "Неверно расчитана средняя оценка для фильма с несколькими оценками");
    }

    @Test
    @DisplayName("Расчет средней оценки для фильма без рейтинга или с null рейтингом")
    void calculateAverageForEmptyRating() {
        double actualAverageRating = movieService.calculateAverageRating(testMovie);
        assertEquals(0.0, actualAverageRating, "У фильма без рейтинга средняя оценка 0.0");
    }

    @Test
    @DisplayName("расчет средней оценки у null фильма")
    void addRateToNullMovie() {
        assertThrows(NullPointerException.class, () -> movieService.calculateAverageRating(null),
                "Расчет средней оценки у null фильма вызывает NullPointerException");
    }

}
