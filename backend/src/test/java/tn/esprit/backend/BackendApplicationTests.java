package tn.esprit.backend;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BackendApplicationTests {

    @Test
    void contextLoads() {
        // This line is added intentionally to make the test fail and trigger the email
        org.junit.jupiter.api.Assertions.assertEquals(1, 2, "This test is supposed to fail to test the Jenkins email notification");
    }

}