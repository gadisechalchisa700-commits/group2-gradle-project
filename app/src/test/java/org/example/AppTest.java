
package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void studentMessageIsCorrect() {
        App app = new App();

        String result = app.getStudentMessage();

        assertEquals(
          "Welcome to Group 2 Software Engineering!",
result
        );
    }

    @Test
    void studentMessageIsNotNull() {
        App app = new App();

        assertNotNull(app.getStudentMessage());
    }
}
