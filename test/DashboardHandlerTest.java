import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class DashboardHandlerTest {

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
}