package task2;

import org.junit.jupiter.api.BeforeEach;

public class SetUp {
    UserValidator userValidator;

    @BeforeEach
    public void setUp() {
        userValidator = new UserValidator();
    }
}
