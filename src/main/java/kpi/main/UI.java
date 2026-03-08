package kpi.main;


public class UI {
    public static void printMenu() {
        System.out.println("---------------------------------");
        System.out.println(" ШКОЛА  " + Main.school.getName());
        System.out.println("1. Додати учня");
        System.out.println("2. Змінити ім'я учня");
        System.out.println("3. Список учнів");
        System.out.println("4. Видалити учня");
        System.out.println("5. Додати дисципліну");
        System.out.println("6. Список дисциплін");
        System.out.println("7. Змінити кількість годин дисципліни");
        System.out.println("8. Видалити дисципліну");
        System.out.println("9. Додати оцінку учню");
        System.out.println("10. Показати інформацію про школу");
        System.out.println("11. Подивитись середній бал серед усіх учнів в конкретних дисциплінах");
        System.out.println("12. Змінити рік навчання учня");
        System.out.println("13. Експортувати список студентів в файл students.txt");
        System.out.println("14. Імпортувати список студентів з файлу students.txt");
        System.out.println("0. Вихід");
        System.out.println("---------------------------------");
    }

    public static void addStudent() {
        System.out.print("Введіть ПІБ учня: ");
        String name = Main.scanner.nextLine();
        System.out.print("Введіть рік навчання (клас): ");
        int year = Integer.parseInt(Main.scanner.nextLine());
        Main.school.createStudent(name, year);
        System.out.println("Учня успішно додано!");
    }

    public static void renameStudent() {
        Student student = findStudent();
        if (student != null) {
            System.out.print("Введіть нове ПІБ учня: ");
            String newName = Main.scanner.nextLine();
            Main.school.renameStudent(student, newName);
            System.out.println("Ім'я успішно змінено!");
        }
    }

    public static void changeStudentYear(){
        Student student = findStudent();
        if (student != null) {
            Main.school.updateStudentYear(student);
            System.out.println("Рік навчання успішно змінено!");
        }
    }

    private static Student findStudent() {
        System.out.print("Введіть ПІБ учня: ");
        String name = Main.scanner.nextLine();
        for (Student student : Main.school.getStudents()) {
            if (student.getFullName().equalsIgnoreCase(name)) {
                return student;
            }
        }
        System.out.println("Учня з таким іменем не існує!");
        return null;
    }

    public static void showAllStudents() {
        if (Main.school.getStudents().isEmpty()) {
            System.out.println("Немає жодного учня.");
            return;
        }
        for (Student student : Main.school.getStudents()) {
            System.out.println(Main.school.getStudentInfo(student));
        }
    }

    public static void deleteStudent() {
        Student student = findStudent();
        if (student != null) {
            Main.school.deleteStudent(student);
            System.out.println("Учня успішно видалено!");
        }
    }

    public static void addDiscipline() {
        System.out.print("Введіть назву дисципліни: ");
        String name = Main.scanner.nextLine();
        System.out.print("Введіть кількість годин: ");
        int hours = Integer.parseInt(Main.scanner.nextLine());
        Main.school.createDiscipline(name, hours);
        System.out.println("Дисципліну успішно додано!");
    }

    public static void showAllDisciplines() {

        if (Main.school.getDisciplines().isEmpty()) {
            System.out.println("Дисциплін поки немає.");
            return;
        }
        for (Discipline discipline : Main.school.getDisciplines()) {
            System.out.println(Main.school.getDisciplineInfo(discipline));
        }
    }

    public static void updateDiscipline() {
        Discipline discipline = findDiscipline();
        if (discipline != null) {
            System.out.print("Введіть нову кількість годин: ");
            int newHours = Integer.parseInt(Main.scanner.nextLine());
            Main.school.updateDisciplineHours(discipline, newHours);
            System.out.println("Кількість годин оновлено!");
        }
    }

    private static Discipline findDiscipline() {
        System.out.print("Введіть назву дисципліни: ");
        String name = Main.scanner.nextLine();
        for (Discipline discipline : Main.school.getDisciplines()) {
            if (discipline.getName().equalsIgnoreCase(name)) {
                return discipline;
            }
        }
        System.out.println("Дисципліни з такою назвою не існує.");
        return null;
    }

    public static void deleteDiscipline() {
        Discipline discipline = findDiscipline();
        if (discipline != null) {
            Main.school.deleteDiscipline(discipline);
            System.out.println("Дисципліну успішно видалено!");
        }
    }

    public static void addStudentGrade() {
        if (Main.school.getStudents().isEmpty() || Main.school.getDisciplines().isEmpty()) {
            System.out.println("Немає учнів, або дисциплін!");
            return;
        }

        Student student = findStudent();
        if (student == null) return;
        Discipline discipline = findDiscipline();
        if (discipline == null) return;
        System.out.print("Введіть отриману оцінку: ");
        int grade = Integer.parseInt(Main.scanner.nextLine());
        student.writeTest(discipline, grade);
        System.out.println("Оцінку успішно додано!");
    }

    public static void showAverageDisciplinesScore() {
        if (Main.school.getDisciplines().isEmpty()) {
            System.out.println("Дисциплін немає!");
            return;
        }
        for (Discipline discipline : Main.school.getDisciplines()) {
            double averageScore = Main.school.allAverageDisciplineScore(discipline);
            System.out.println(discipline.getName() + ": " + averageScore);
        }
    }
}

