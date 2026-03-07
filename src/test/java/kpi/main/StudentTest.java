package kpi.main;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StudentTest {
    @Test
    void testSetInvalidStudyYearThrowsException() {
        Student student = new Student("Коваленко Андрій Миколайович", 5);
        assertThrows(IllegalArgumentException.class, () -> student.setStudyYear(12));
    }

    @Test
    void testWriteTest() {
        Student student = new Student("Коваленко Андрій Миколайович", 5);
        Discipline discipline = new Discipline("Математика", 100);
        student.writeTest(discipline, 10);
        assertEquals(true, student.getGrades().get(discipline).contains(10));
    }

    @Test
    void testAverageDisciplineScore() {
        Student student = new Student("Лавренко Анна Василівна", 10);
        Discipline math = new Discipline("Математика", 100);
        student.writeTest(math, 10);
        student.writeTest(math, 8);
        assertEquals(9.0, student.averageDisciplineScore(math));
    }
    @Test
    void testAverageDisciplineScoreIsEmpty() {
        Student student = new Student("Мартинюк Олег Сергійович", 9);
        assertEquals(0.0, student.averageScore());
    }
    @Test
    void testAverageScore() {
        Student student = new Student("Мартинюк Олег Сергійович", 9);
        Discipline math = new Discipline("Математика", 100);
        Discipline history = new Discipline("Історія", 50);
        student.writeTest(math, 10);
        student.writeTest(history, 8);
        assertEquals(9.0, student.averageScore());
    }
    @Test
    void testAverageScoreIsEmpty() {
        Student student = new Student("Мартинюк Олег Сергійович", 9);
        assertEquals(0.0, student.averageScore());
    }
}
