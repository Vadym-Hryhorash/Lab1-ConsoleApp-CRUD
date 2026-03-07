package kpi.main;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DisciplineTest {

    @Test
    void testGetComplexityReturnsEasy() {
        Discipline math = new Discipline("Математика", 50);
        String actualComplexity = math.getComplexity();
        assertEquals("Легка", actualComplexity);
    }
    @Test
    void testGetComplexityReturnsMedium() {
        Discipline math = new Discipline("Математика", 90);
        String actualComplexity = math.getComplexity();
        assertEquals("Середня", actualComplexity);
    }
    @Test
    void testGetComplexityReturnsHard() {
        Discipline math = new Discipline("Математика", 120);
        String actualComplexity = math.getComplexity();
        assertEquals("Складна", actualComplexity);
    }
}
