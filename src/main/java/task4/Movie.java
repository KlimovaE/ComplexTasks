package task4;

public class Movie {
    private String movieName;
    private String movieType;
    private int year;

    public Movie(String movieName, int year, String movieType) {
        this.movieName = movieName;
        this.year = year;
        this.movieType = movieType;
    }

    public String getMovieName() {
        return movieName;
    }

    public int getYear() {
        return year;
    }

    public String getMovieType() {
        return movieType;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "movieName='" + movieName + '\'' +
                ", movieType='" + movieType + '\'' +
                ", year=" + year +
                '}';
    }
}
