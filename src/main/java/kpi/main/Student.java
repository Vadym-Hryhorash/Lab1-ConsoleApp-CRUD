package kpi.main;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Student {
    private String fullName;
    private int studyYear;
    private Map<Discipline, List<Integer>> grades;
    public Student(String fullName, int studyYear) {
        setFullName(fullName);
        setStudyYear(studyYear);
        this.grades = new HashMap<>();
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Ім'я не може бути пустим!");
        }
        this.fullName = fullName;
    }

    public int getStudyYear(){
        return studyYear;
    }

    public void setStudyYear(int studyYear){
        if(studyYear < 1 || studyYear > 11){
            throw new IllegalArgumentException("Параметр навчального року може бути лише в межах 1-11 включно!");
        }
        this.studyYear = studyYear;
    }

    public Map<Discipline, List<Integer>> getGrades() {
        return grades;
    }

    public void writeTest(Discipline discipline, int grade) {
        grades.putIfAbsent(discipline, new ArrayList<>());
        grades.get(discipline).add(grade);
    }

    public double averageDisciplineScore(Discipline discipline) {
        List<Integer> disciplineGrades = grades.get(discipline);

        if (disciplineGrades == null || disciplineGrades.isEmpty()) {
            return 0.0;
        }

        int sum = 0;
        for (int grade : disciplineGrades) {
            sum += grade;
        }
        return (double) sum / disciplineGrades.size();
    }

    public double averageScore() {
        if (grades.isEmpty()) {
            return 0.0;
        }

        int totalSum = 0;
        int gradesCount = 0;

        for (List<Integer> disciplineGrades : grades.values()) {
            for (int grade : disciplineGrades) {
                totalSum += grade;
                gradesCount++;
            }
        }

        if (gradesCount == 0) {
            return 0.0;
        }
        return (double) totalSum / gradesCount;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object){
            return true;
        }
        if (object == null || this.getClass() != object.getClass()){
            return false;
        }
        Student student = (Student) object;
        return this.studyYear == student.studyYear && this.fullName.equalsIgnoreCase(student.fullName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fullName.toLowerCase(), studyYear);
    }

    @Override
    public String toString() {
        return "Учень: " + fullName + " (" + studyYear + " клас), Середній бал: " + averageScore();
    }
}
