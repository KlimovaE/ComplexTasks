package task6;

import org.junit.jupiter.api.BeforeEach;

public class SetUp {

    TaskService taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskService();
    }
}

