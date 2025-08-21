package task4;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SortMovieByAverageRatingesTest extends SetUp {
    /*
    cортировка фильмов с разными рейтингами
    cортировка фильмов с одинаковыми рейтингами
    cортировка фильмов - один фильм без рейтинга ?
     */

    static Movie m1 = new Movie("Терминатор", 1990, "боевик");
    static Movie m2 = new Movie("Гарри Поттер", 1999, "фентези");
    static Movie m3 = new Movie("Властелин колец", 2001, "фентези");
    static Movie m4 = new Movie("Матрица", 1999, "фантастика");
    static Movie m5 = new Movie("Фильм без рейтинга", 1990, "драма");


    private static Stream<Arguments> generateMovieWithRatings() {
        return Stream.of(
                Arguments.of(
                        Map.of(
                                m2, List.of(8,9,8),//8.33
                                m1, List.of(10, 10, 9),//9.67
                                m3, List.of(7,7,8)//7.33
                ),
                        List.of(m1,m2,m3)),
                Arguments.of(
                        new LinkedHashMap<>(){{
                                put(m1, List.of(8,8,8));//8.0
                                put(m2, List.of(8, 8, 9));//8.0
                                put(m3, List.of(8,8,8));//8.0
                        }},
                        List.of(m1,m2,m3)),

                Arguments.of(
                        Map.of(
                                m2, List.of(8,9,8),//8.33
                                m1, List.of(10, 10, 9),//9.67
                                m3, List.of()//7.33
                        ),
                        List.of(m1,m2))

        );
    }

    @ParameterizedTest
    @MethodSource("generateMovieWithRatings")
    @DisplayName("Cортировка фильмов с разными рейтингами")
    void sortedMovieWithDifferentRating(Map<Movie, List<Number>> movieWithRatings, List<Movie> expectedSortedMovieList) {
        movieWithRatings.forEach((movie, ratings
                ) -> ratings.forEach(rating ->movieService.addRating(movie, rating))
                );
        List<Movie> actualSortedMovieList = movieService.sortMovieByAverageRating();
        assertEquals(expectedSortedMovieList, actualSortedMovieList,
                "Фильмы отсортированы неверно");
    }
}
