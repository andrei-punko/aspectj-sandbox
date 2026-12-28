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
    public void testBeforeSetNameAdvice() {
        User user = new User();

        user.setName("Andrei");

        assertThat(LogsCollector.text().lines()).containsExactly(
            "BEFORE setName() method call"
        );
    }

    @Test
    public void testAroundSetAgeAdvice() {
        User user = new User();

        user.setAge(37);

        assertThat(LogsCollector.text().lines()).containsExactly(
            "AROUND setAge() method call - first part",
            "Parameter is 37",
            "AROUND setAge() method call - second part"
        );
    }

    @Test
    public void testBeforeAndAfterPrintHelloAdvices() {
        User user = new User();
        user.setName("Andrei");
        user.setAge(37);
        LogsCollector.clear();

        user.printHello();

        assertThat(LogsCollector.text().lines()).containsExactly(
            "BEFORE printHello() method call",
            "Hello, Andrei! You are 37 years old!",
            "AFTER printHello() method call"
        );
    }
}
