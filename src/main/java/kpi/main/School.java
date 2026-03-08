package kpi.main;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class School {
    private String name;
    private int foundationYear;
    private List<Student> students;
    private List<Discipline> disciplines;

    public School(int foundationYear, String name) {
        setName(name);
        setFoundationYear(foundationYear);
        this.students = new ArrayList<>();
        this.disciplines = new ArrayList<>();
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Назва школи не може бути порожньою!");
        }
        this.name = name;
    }

    public int getFoundationYear() {
        return foundationYear;
    }

    public void setFoundationYear(int foundationYear) {
        int currentYear = Year.now().getValue();
        if (foundationYear > currentYear || foundationYear < 0) {
            throw new IllegalArgumentException("Ви ввели некоректні дані!");
        }
        this.foundationYear = foundationYear;
    }
    public void setStudents(List<Student> students){
        this.students = students;
    }
    public int getSchoolAge() {
        return Year.now().getValue() - foundationYear;
    }

    public List<Student> getStudents() {
        return students;
    }

    public List<Discipline> getDisciplines() {
        return disciplines;
    }

    public Student createStudent(String name, int year) {
        if(students.contains(new Student(name, year))){
            throw new IllegalArgumentException("Учень з такими даними вже існує!");
        }
        Student newStudent = new Student(name, year);
        students.add(newStudent);
        return newStudent;
    }

    public String getStudentInfo(Student student) {
        if (!students.contains(student)) {
            throw new IllegalArgumentException("Такого учня не існує!");
        }
        return student.toString();
    }

    public void updateStudentYear(Student student) {
        if (!students.contains(student)) {
            throw new IllegalArgumentException("Такого учня не існує!");
        }
        else if (student.getStudyYear() >= 11) {
            deleteStudent(student);
        } else {
            student.setStudyYear(student.getStudyYear() + 1);
        }
    }

    public void renameStudent(Student student, String newName) {
        if (students.contains(student)) {
            student.setFullName(newName);
        }
    }

    public void deleteStudent(Student student) {
        students.remove(student);
    }

    public Discipline createDiscipline(String name, int hours) {
        if(disciplines.contains(new Discipline(name, hours))){
            throw new IllegalArgumentException("Така дисципліна вже існує!");
        }
        Discipline newDiscipline = new Discipline(name, hours);
        disciplines.add(newDiscipline);
        return newDiscipline;
    }

    public String getDisciplineInfo(Discipline discipline) {
        if (!disciplines.contains(discipline)) {
            return "Дисципліну не знайдено!";
        }
        return discipline.toString();
    }

    public void updateDisciplineHours(Discipline discipline, int newHours) {
        if (disciplines.contains(discipline)) {
            discipline.setHours(newHours);
        }
    }

    public void deleteDiscipline(Discipline discipline) {
        disciplines.remove(discipline);
    }

    public double allAverageDisciplineScore(Discipline discipline) {
        double totalSum = 0;
        int studentsCount = 0;
        for (Student student : students) {
            double studentDisciplineAverage = student.averageDisciplineScore(discipline);

            if (studentDisciplineAverage > 0) {
                totalSum += studentDisciplineAverage;
                studentsCount++;
            }
        }

        if (studentsCount == 0)
        {
            return 0.0;
        }
        return totalSum / studentsCount;
    }

    public double allAverageScore() {
        double totalSum = 0;
        int studentsWithScores = 0;

        for (Student student : students) {
            double studentAverage = student.averageScore();
            if (studentAverage > 0) {
                totalSum += studentAverage;
                studentsWithScores++;
            }
        }

        if (studentsWithScores == 0) return 0.0;
        return totalSum / studentsWithScores;
    }

    public String getSchoolInfo() {
        return "Рік заснування школи: " + foundationYear + "   Вік: " + getSchoolAge() + " років" +
                "\nКількість учнів: " + students.size() + "   Кількість дисциплін: " + disciplines.size() +
                "\nСередній бал усіх учнів з усіх предметів: " + allAverageScore();
    }

    @Override
    public boolean equals(Object object) {
        if (this == object){
            return true;
        }
        if (object == null || getClass() != object.getClass()){
            return false;
        }
        School school = (School) object;
        return this.foundationYear == school.foundationYear && this.name.equalsIgnoreCase(school.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase(), foundationYear);
    }
}
