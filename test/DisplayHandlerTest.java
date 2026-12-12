import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class DisplayHandlerTest {

    //1
    @Test
    void DisplayHandler_displaySubject() {

        Subject subject1 = new Subject("Math", "MATH503", 15);
        Subject subject2 = new Subject("OOP", "COMP503", 15);
        SubjectOperator operator = new SubjectOperator();
        DisplayHandler displayHandler = new DisplayHandler(operator);

        operator.addSubject(subject1);
        operator.addSubject(subject2);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {

            System.setOut(new PrintStream(output));
            displayHandler.displaySubjects();

        } finally {

            System.setOut(originalOut);

        }

        String capturedOutput = output.toString();
        assertTrue(capturedOutput.contains("Math | MATH503 | 15 credits"));
        assertTrue(capturedOutput.contains("OOP | COMP503 | 15 credits"));

    }

    //2
    @Test
    void DisplayHandler_displaySubjectEmpty() {

        SubjectOperator operator = new SubjectOperator();
        DisplayHandler displayHandler = new DisplayHandler(operator);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {

            System.setOut(new PrintStream(output));
            displayHandler.displaySubjects();

        } finally {

            System.setOut(originalOut);

        }

        String capturedOutput = output.toString();
        assertTrue(capturedOutput.contains("No subjects found!"));

    }

    //3
    @Test
    void DisplayHandler_displayAssignment() {

        Subject subject = new Subject("Math", "MATH503", 15);
        Assignment assignment = new Assignment("ass1", "1/2/3", "4/5/6");
        SubjectOperator operator = new SubjectOperator();
        DisplayHandler displayHandler = new DisplayHandler(operator);

        operator.addSubject(subject);
        subject.addAssignment(assignment);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {

            System.setOut(new PrintStream(output));
            displayHandler.displayAssignments(subject);

        } finally {

            System.setOut(originalOut);

        }

        String capturedOutput = output.toString();
        assertTrue(capturedOutput.contains("ass1 | 1/2/3 | 4/5/6"));

    }

    //4
    @Test
    void DisplayHandler_displayAssignmentEmpty() {

        Subject subject = new Subject("Math", "MATH503", 15);
        SubjectOperator operator = new SubjectOperator();
        DisplayHandler displayHandler = new DisplayHandler(operator);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {

            System.setOut(new PrintStream(output));
            displayHandler.displayAssignments(subject);

        } finally {

            System.setOut(originalOut);

        }

        String capturedOutput = output.toString();
        assertTrue(capturedOutput.contains("No assignments found!"));

    }

}