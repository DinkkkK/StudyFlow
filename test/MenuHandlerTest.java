import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class MenuHandlerTest {

    //1
    @Test
    void MenuHandler_showMainMenu() {

        MenuHandler menuHandler = new MenuHandler();
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {

            System.setOut(new PrintStream(output));
            menuHandler.showMainMenu();

        } finally {

            System.setOut(originalOut);

        }

        String capturedOutput = output.toString();
        assertTrue(capturedOutput.contains("1. Dashboard"));
        assertTrue(capturedOutput.contains("2. Subjects"));
        assertTrue(capturedOutput.contains("3. Exit"));
        assertTrue(capturedOutput.contains("Select: "));

    }

}