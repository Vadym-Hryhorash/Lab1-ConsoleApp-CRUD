
package kpi.main;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class DataManager {

    public void exportStudents(List<Student> students, String filePath) throws IOException {
        List<Student> sortedStudents = new ArrayList<>(students);

        for (int i = 0; i < sortedStudents.size() - 1; i++) {
            for (int j = 0; j < sortedStudents.size() - i - 1; j++) {
                Student student1 = sortedStudents.get(j);
                Student student2 = sortedStudents.get(j + 1);

                if (student1.getFullName().compareToIgnoreCase(student2.getFullName()) > 0) {
                    sortedStudents.set(j, student2);
                    sortedStudents.set(j + 1, student1);
                }
            }
        }

        PrintWriter writer = new PrintWriter(filePath);
        for (Student student : sortedStudents) {

            String line = student.getFullName() + "," + student.getStudyYear();

            for (Map.Entry<Discipline, List<Integer>> entry : student.getGrades().entrySet()) {
                String disciplineName = entry.getKey().getName();

                String gradeString = "";
                for (int grade : entry.getValue()) {
                    gradeString += grade + " ";
                }

                line += "," + disciplineName + ":" + gradeString.trim();
            }
            writer.println(line);
        }
        writer.close();
    }

    public List<Student> importStudents(List<Discipline> schoolDisciplines, String filePath) throws IOException {
        List<Student> importedStudents = new ArrayList<>();
        Scanner scanner = new Scanner(new File(filePath));

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(",");

            if (parts.length >= 2) {
                String name = parts[0];
                int year = Integer.parseInt(parts[1]);
                Student student = new Student(name, year);

                for (int i = 2; i < parts.length; i++) {

                    String[] disciplineAndGrades = parts[i].split(":");
                    if (disciplineAndGrades.length == 2) {
                        String disciplineName = disciplineAndGrades[0];
                        String[] gradesArray = disciplineAndGrades[1].split(" ");

                        Discipline foundDiscipline = null;
                        for (Discipline discipline : schoolDisciplines) {
                            if (discipline.getName().equalsIgnoreCase(disciplineName)) {
                                foundDiscipline = discipline;
                                break;
                            }
                        }

                        if (foundDiscipline != null) {
                            for (String grade : gradesArray) {
                                student.writeTest(foundDiscipline, Integer.parseInt(grade));
                            }
                        }
                    }
                }
                importedStudents.add(student);
            }
        }
        scanner.close();
        return importedStudents;
    }
}