package task4;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class MovieService {
    // добавления оценки к фильму(потокобезопасным и валидировать оценку)
    //расчет средней оценки для каждого фильм
    //сортировки фильмов по средней оценке

    //фильм:[5,8,6,7]

    private Map<Movie, List<Rating<?>>> movieRatings = new LinkedHashMap<>();

    public Map<Movie, List<Rating<?>>> getMovieRatings() {
        return movieRatings;
    }

    public synchronized <T extends Number> void addRating(Movie movie, T rate) {
        List<Rating<?>> ratings =  movieRatings.get(movie);

        if(ratings == null) {
            ratings = new CopyOnWriteArrayList<>();
            movieRatings.put(movie, ratings);
        }

        Rating<T> newRating = new Rating<>(rate);
        ratings.add(newRating);

    }

    public double calculateAverageRating(Movie movie) {
        List<Rating<?>> ratings =  movieRatings.get(movie);
        if(ratings == null || ratings.isEmpty()) {
            return 0;
        }

        return ratings.stream()
                .mapToDouble(r ->r.getRating().doubleValue())
                .average()
                .orElse(0);

    }

    public List<Movie> sortMovieByAverageRating() {
        return movieRatings.entrySet().stream()
                .sorted((entry1, entry2) ->
                        Double.compare(calculateAverageRating(entry2.getKey()), calculateAverageRating(entry1.getKey())))

                .map(Map.Entry::getKey)
                .toList();
    }
}
