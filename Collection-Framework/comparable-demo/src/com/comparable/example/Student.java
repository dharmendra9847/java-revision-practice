package com.comparable.example;

import java.util.Objects;

/**
 * Represents a Student, naturally ordered by GPA in ascending order.
 */
public class Student implements Comparable<Student> {

    private String name;
    private double gpa;

    // --- Constructor ---
    public Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }

    // --- Getters and Setters ---
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    // --- Comparable Implementation ---
    @Override
    public int compareTo(Student other) {
        // Safe comparison for floating-point numbers
//        return Double.compare(this.gpa, other.gpa); // Ascending Order
        return Double.compare(other.gpa, this.gpa); // Descending Order
//        return this.name.compareTo(other.name); // Sort by name
    }

    // --- Identity & Equality ---
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Student student = (Student) obj;
        return Double.compare(gpa, student.gpa) == 0 &&
                Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, gpa);
    }

    // --- String Representation ---
    @Override
    public String toString() {
        return "name=" + name + ", gpa=" + gpa;
    }
}