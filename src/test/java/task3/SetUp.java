package task3;

import org.junit.jupiter.api.BeforeEach;

public class SetUp {
    GradeService gradeService;

    @BeforeEach
    public void setUp() {
        gradeService = new GradeService<>();
    }
}
