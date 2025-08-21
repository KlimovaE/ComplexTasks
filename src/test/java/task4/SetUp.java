package task4;

import org.junit.jupiter.api.BeforeEach;

public class SetUp {
    MovieService movieService;

    @BeforeEach
    public void setUp() {
        movieService = new MovieService();
    }
}
