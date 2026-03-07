package kpi.main;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SchoolTest {

    @Test
    void testCreateStudentThrowsException() {
        School school = new School(1990, "№1");
        school.createStudent("Шевченко Микита Олександрович", 5);
        assertThrows(IllegalArgumentException.class, () -> school.createStudent("Шевченко Микита Олександрович", 5));
    }

    @Test
    void testUpdateStudentYearGraduation() {
        School school = new School(1990, "№1");
        Student student = school.createStudent("Випускник", 11);
        school.updateStudentYear(student);
        assertEquals(false, school.getStudents().contains(student));
    }

    @Test
    void testAllAverageScore() {
        School school = new School(1990, "Ліцей");
        Student student1 = school.createStudent("Учень 1", 5);
        Student student2 = school.createStudent("Учень 2", 5);
        Discipline math = school.createDiscipline("Математика", 100);
        student1.writeTest(math, 10);
        student2.writeTest(math, 8);
        assertEquals(9.0, school.allAverageScore());
    }
}
