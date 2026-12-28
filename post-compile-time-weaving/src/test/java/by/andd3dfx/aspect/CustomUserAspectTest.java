package by.andd3dfx.aspect;

import by.andd3dfx.dto.User;
import by.andd3dfx.logger.LogsCollector;
import org.junit.Before;
import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CustomUserAspectTest {

    @Before
    public void setUp() {
        LogsCollector.clear();
    }

    @Test
    public void testAspects() {
        User user = new User();
        user.setName("Andrei");
        user.setAge(37);
        user.printHello();

        assertThat(LogsCollector.text()).isEqualTo(EXPECTED_LOG);
    }

    private static final String EXPECTED_LOG = "BEFORE setName() method call" +
        "AROUND setAge() method call - first part" +
        "Parameter is 37" +
        "AROUND setAge() method call - second part" +
        "BEFORE printHello() method call" +
        "Hello, Andrei! You are 37 years old!" +
        "AFTER printHello() method call";
}
