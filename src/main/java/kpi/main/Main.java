package kpi.main;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static final Scanner scanner = new Scanner(System.in);
    public static final School school = new School(1990, "№56");
    public static final DataManager manager = new DataManager();
    public static final String filePath = "src/main/resources/students.txt";

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        school.createDiscipline("Математика", 120);
        school.createDiscipline("Українська література", 90);

        boolean isRunning = true;
        while (isRunning) {
            UI.printMenu();
            System.out.print("Оберіть дію: ");
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        UI.addStudent();
                        break;
                    case "2":
                        UI.renameStudent();
                        break;
                    case "3":
                        System.out.println("----------------------------");
                        System.out.println(" СПИСОК УЧНІВ");
                        UI.showAllStudents();
                        break;
                    case "4":
                        UI.deleteStudent();
                        break;
                    case "5":
                        UI.addDiscipline();
                        break;
                    case "6":
                        System.out.println("----------------------------");
                        System.out.println(" СПИСОК ДИСЦИПЛІН");
                        UI.showAllDisciplines();
                        break;
                    case "7":
                        UI.updateDiscipline();
                        break;
                    case "8":
                        UI.deleteDiscipline();
                        break;
                    case "9":
                        UI.addStudentGrade();
                        break;
                    case "10":
                        System.out.println("----------------------------");
                        System.out.println(" ІНФОРМАЦІЯ ПРО ШКОЛУ");
                        System.out.println(school.getSchoolInfo());
                        break;
                    case "11":
                        System.out.println("----------------------------");
                        System.out.println(" СЕРЕДНІ ОЦІНКИ УЧНІВ ПО ПРЕДМЕТАХ");
                        UI.showAverageDisciplinesScore();
                        break;
                    case "12":
                        UI.changeStudentYear();
                        break;
                    case "13":
                        manager.exportStudents(school.getStudents(), filePath);
                        break;
                    case "14":
                        school.setStudents(manager.importStudents(school.getDisciplines(), filePath));
                        break;
                    case "0":
                        isRunning = false;
                        System.out.println("Завершення програми.");
                        break;
                    default:
                        System.out.println("Невідома команда.");
                }
            } catch (IllegalArgumentException exception) {
                System.out.println("Помилка вводу некоректних даних: " + exception.getMessage());
            } catch (Exception exception) {
                System.out.println("Помилка: " + exception.getMessage());
            }
        }
    }
}