import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class DashboardHandlerTest {

    //1
    @Test
    void DashboardHandler_addAssignment() {

        Subject subject = new Subject("Math", "Math503", 15);
        Scanner testScanner = new Scanner("1\nMath\nass1\n1/2/3\n4/5/6\n~");
        MenuController input = new MenuController(testScanner);
        SubjectOperator operator = new SubjectOperator();
        DisplayHandler displayHandler = new DisplayHandler(operator);
        DashboardHandler dashboardHandler = new DashboardHandler(input,operator,displayHandler);

        operator.addSubject(subject);

        dashboardHandler.handleDashboard();

        Assignment assignmentChecker = subject.findAssignment("ass1");

        assertNotNull(assignmentChecker);
        assertEquals("ass1",assignmentChecker.getTitle());
        assertEquals("1/2/3",assignmentChecker.getGivenDate());
        assertEquals("4/5/6",assignmentChecker.getDueDate());

    }

    //2
    @Test
    void DashboardHandler_viewAssignment() {

        Subject subject = new Subject("Math", "Math503", 15);
        Scanner testScanner = new Scanner("2\nMath");
        Assignment assignment = new Assignment("ass1","1/2/3", "4/5/6");
        MenuController input = new MenuController(testScanner);
        SubjectOperator operator = new SubjectOperator();
        DisplayHandler displayHandler = new DisplayHandler(operator);
        DashboardHandler dashboardHandler = new DashboardHandler(input, operator, displayHandler);

        operator.addSubject(subject);
        subject.addAssignment(assignment);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {

            System.setOut(new PrintStream(output));
            dashboardHandler.handleDashboard();

        } finally {

            System.setOut(originalOut);
        }

        String capturedOutput = output.toString();
        assertTrue(capturedOutput.contains("Assignment for: Math"));
        assertTrue(capturedOutput.contains("ass1 | 1/2/3 | 4/5/6"));
    }

    //3
    @Test
    void DashboardHandler_removeAssignment() {

        Subject subject = new Subject("Math", "Math503", 15);
        Assignment assignment1 = new Assignment("ass1","1/2/3","4/5/6");
        Assignment assignment2 = new Assignment("ass2","1/2/3","4/5/6");
        Scanner testScanner = new Scanner("3\nMath\nass1");
        MenuController input = new MenuController(testScanner);
        SubjectOperator operator = new SubjectOperator();
        DisplayHandler displayHandler = new DisplayHandler(operator);
        DashboardHandler dashboardHandler = new DashboardHandler(input, operator, displayHandler);

        operator.addSubject(subject);
        subject.addAssignment(assignment1);
        subject.addAssignment(assignment2);
        dashboardHandler.handleDashboard();

        Assignment checker1 = subject.findAssignment("ass1");
        Assignment checker2 = subject.findAssignment("ass2");

        assertNull(checker1);
        assertNotNull(checker2);

    }

    //4
    @Test
    void DashboardHandler_changeAssignment() {

        Subject subject = new Subject("Math", "Math503", 15);
        Assignment assignment = new Assignment("ass1", "1/2/3", "4/5/6");
        Scanner testScanner = new Scanner("4\nMath\nass1\nass2\n7/8/9\n10/11/12");
        MenuController input = new MenuController(testScanner);
        SubjectOperator operator = new SubjectOperator();
        DisplayHandler displayHandler = new DisplayHandler(operator);
        DashboardHandler dashboardHandler = new DashboardHandler(input, operator, displayHandler);

        operator.addSubject(subject);
        subject.addAssignment(assignment);
        dashboardHandler.handleDashboard();

        assertEquals("ass2",assignment.getTitle());
        assertEquals("7/8/9",assignment.getGivenDate());
        assertEquals("10/11/12",assignment.getDueDate());

    }
}