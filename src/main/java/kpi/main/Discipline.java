package kpi.main;

import java.util.Objects;

public class Discipline {
    private String name;
    private int hours;
    public Discipline(String name, int hours) {
        setName(name);
        setHours(hours);
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Назва дисципліни не може бути порожньою!");
        }
        this.name = name;
    }
    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Кількість годин має бути більшою за нуль!");
        }
        this.hours = hours;
    }

    public String getComplexity() {
        if (hours < 60) {
            return "Легка";
        } else if (hours <= 90) {
            return "Середня";
        } else {
            return "Складна";
        }
    }

    @Override
    public boolean equals(Object object) {
        if (this == object){
            return true;
        }
        if (object == null || this.getClass() != object.getClass()){
            return false;
        }
        Discipline discipline = (Discipline) object;
        return this.name.equalsIgnoreCase(discipline.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase());
    }

    @Override
    public String toString() {
        return "Дисципліна: '" + name + "' (" + hours + " год., Складність: " + getComplexity() + ")";
    }
}
