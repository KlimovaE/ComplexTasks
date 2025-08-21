package task1;

import org.junit.jupiter.api.BeforeEach;

public class SetUp {
    EntityManager entityManager;

    @BeforeEach
    public void setUp() {
        entityManager = new EntityManager<>();
    }
}
