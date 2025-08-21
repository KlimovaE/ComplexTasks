package task4;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AddRatingTest extends SetUp{
    /*
    Позитивные кейсы:
    1. Добавлению к несущ фильму
    Добавление оценок разного типа int, double, float, long - 5, 5, 7.5, 3.5
    Добавление оценок разного типа одному фильму

    2.Добавление оценки к сущ фильму
    Добавление одинаковых оценок

    Граничные значения
    1, 2, 9, 10, 1.1, 9.9, 10.0, 1.0

    Негативные
    InvalidRatingException
    Граничные значения
    0, 0.0, 11, 10.1, 0.9
    добавление null оценки

    NPE
    добавление оценки к null фильму

     */

    Movie testMovie = new Movie("Терминатор", 1990, "боевик");
    int listSize;

    private static Stream<Arguments> generateValidRateCornerCases() {
        return Stream.of(
                Arguments.of(1, 1),
                Arguments.of(2, 2),
                Arguments.of(9, 9),
                Arguments.of(10, 10),
                Arguments.of(1.1, 1.1),
                Arguments.of(9.9, 9.9),
                Arguments.of(10.0, 10.0),
                Arguments.of(1.0, 1.0)
        );

    }



        private static Stream<Arguments> generateValidRateDifferentTypes() {
            return Stream.of(
                    Arguments.of(5, 5),
                    Arguments.of(5L, 5L),
                    Arguments.of(7.5d, 7.5d),
                    Arguments.of(3.5f, 3.5f)
            );
        }
    private static Stream<Arguments> generateInvalidRateCornerCases() {
        return Stream.of(
                Arguments.of(0),
                Arguments.of(11),
                Arguments.of(10.1),
                Arguments.of(0.9),
                Arguments.of(0.0),
                Arguments.of(-5),
                Arguments.of(-3.5)

        );
    }

    private static Stream<Arguments>generateRateWithDifferentTypesToSingleMovie() {
        return Stream.of(
                Arguments.of(Arrays.asList(5, 10L, 7.5d, 3.5f), Arrays.asList(5, 10L, 7.5d, 3.5f))
        );
    }

 void testListRate(List<Number> expectedRates) {
     List<Rating<?>> actualRates = movieService.getMovieRatings().get(testMovie);
     List<Number> actualRatesList = new ArrayList<>();
     for (Rating<?> rate : actualRates) {
         actualRatesList.add(rate.getRating());
     }
    assertEquals(listSize, actualRates.size(), "Cписок оценок должен быть равен " + listSize);
    assertEquals(expectedRates, actualRatesList, "Списки поставленных и полученных оценок должны совпадать");
}

    void restSingleRate(Number expectedRate) {
        List<Rating<?>> actualRating = movieService.getMovieRatings().get(testMovie);
        Number actualRate = actualRating.get(0).getRating();
        assertEquals(listSize, actualRating.size(), "Добавилась оценка и размер списка должен стать " + listSize);
        assertEquals(expectedRate, actualRate, "Поставленная и полученная оценки должны совпадать");
    }

    //фильм:[Rating(5),Rating(8),Rating(6),Rating(7)]
    @ParameterizedTest
    @MethodSource("generateValidRateDifferentTypes")
    @DisplayName("Возможность добавить оценку любого числового типа")
    void addRatingEveryTypes(Number rate, Number expectedRate) {
        listSize = 1;
        movieService.addRating(testMovie, rate);
        restSingleRate(expectedRate);
    }

    @ParameterizedTest
    @MethodSource("generateValidRateCornerCases")
    @DisplayName("Проверка граничных значений оценок")
    void addValidRating(Number rate, Number expectedRate) {
        listSize = 1;
        movieService.addRating(testMovie, rate);
        restSingleRate(expectedRate);
    }

    @Test
    @DisplayName("Добавление оценки существующему фильму")
    void addRatingToExistMovie() {
        listSize = 2;
        movieService.addRating(testMovie, 4);
        movieService.addRating(testMovie, 5);
        List<Rating<?>> actualRates = movieService.getMovieRatings().get(testMovie);
        testListRate(Arrays.asList(4, 5));
        }

    @Test
    @DisplayName("Добавление одинаковых оценок одному фильму")
    void addDoubleRate() {
        listSize = 2;
        movieService.addRating(testMovie, 5);
        movieService.addRating(new Movie("Терминатор", 1990, "боевик"), 5);
        List<Rating<?>> actualRates = movieService.getMovieRatings().get(testMovie);
        System.out.println(movieService.getMovieRatings().size());
        testListRate(Arrays.asList(5, 5));
    }

    @ParameterizedTest
    @MethodSource("generateRateWithDifferentTypesToSingleMovie")
    @DisplayName("Возможность поставить одному фильму оценки разного числового типа")
    void addRatingDifferentTypesToSingleMovie(List<Number> rates, List<Number> expectedRates) {
        listSize = 4;
        for(Number rate: rates) {
            movieService.addRating(testMovie, rate);
        }
        testListRate(expectedRates);
    }

    @ParameterizedTest
    @MethodSource("generateInvalidRateCornerCases")
    @DisplayName("Добавление оценки невалидного граничного значения")
    void addInValidRating(Number rate) {
        assertThrows(InvalidRatingException.class, () -> movieService.addRating(testMovie, rate),
                "Добавление невалидной оценки вызывает InvalidRatingException");
    }

    @Test
    @DisplayName("Добавление null оценки")
    void addNullRate() {
        assertThrows(InvalidRatingException.class, () -> movieService.addRating(testMovie, null),
                "Добавление невалидной оценки вызывает InvalidRatingException");
    }

    @Test
    @DisplayName("Добавление оценки null фильму")
    void addRateToNullMovie() {
        assertThrows(NullPointerException.class, () -> movieService.addRating(null, 5),
                "Добавление невалидной оценки вызывает NullPointerException");
    }

    @Test
    void addRatingMultiThread() throws InterruptedException {
        int threadCount = 10;
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        for(int i = 0; i <threadCount; i++) {
            executor.execute(() -> movieService.addRating(testMovie, 5));
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.SECONDS);
        System.out.println(movieService.getMovieRatings().get(testMovie).size());
        assertEquals(threadCount, movieService.getMovieRatings().get(testMovie).size(),
                "В многопоточном режиме размер списка оценок должен быть равен количеству запущенных потоков");
    }

    }


