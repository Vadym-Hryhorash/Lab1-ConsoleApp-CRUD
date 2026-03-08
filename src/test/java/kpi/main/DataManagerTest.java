package kpi.main;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DataManagerTest {

    private final String testFile = "testStudents.txt";
    private final DataManager dataManager = new DataManager();

    @Test
    void testExportCreatesFile() throws IOException {
        List<Student> students = new ArrayList<>();
        Student student1 = new Student("Тарас Григорович Шевченко", 4);
        students.add(student1);
        student1 = new Student("Тарас Григорович Шевченко", 7);
        students.add(student1);
        student1 = new Student("Тарас Міхновський Олексійович", 4);
        students.add(student1);

        dataManager.exportStudents(students, testFile);

        File file = new File(testFile);
        assertTrue(file.exists());
    }

    @Test
    void testExportSortsDataCorrectly() throws IOException {

        Student s1 = new Student("Яценюк Іван", 10);
        Student s2 = new Student("Авраменко Анна", 9);

        dataManager.exportStudents(Arrays.asList(s1, s2), testFile);
        List<String> lines = Files.readAllLines(Paths.get(testFile));

        assertEquals("Авраменко Анна,9", lines.get(0));
        assertEquals("Яценюк Іван,10", lines.get(1));
    }

    @Test
    void testImportParsesDataCorrectly() throws IOException {
        PrintWriter writer = new PrintWriter(testFile);
        writer.println("Симоненко Петро,11");
        writer.close();
        List<Discipline> emptyDisciplines = new ArrayList<>();
        List<Student> importedStudents = dataManager.importStudents(emptyDisciplines, testFile);

        assertEquals(1, importedStudents.size());
        assertEquals("Симоненко Петро", importedStudents.getFirst().getFullName());
        assertEquals(11, importedStudents.getFirst().getStudyYear());
    }

    @AfterEach
    void cleanUp() throws IOException {
        Files.deleteIfExists(Paths.get(testFile));
    }

}