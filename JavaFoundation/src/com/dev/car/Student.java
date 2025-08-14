package com.dev.car;

public class Student {
    private String name;
    private int studentId;
    private String department;

    public Student(String name, int studentId, String department) {
        this.name = name;
        this.studentId = studentId;
        this.department = department;
    }

    // 1. Readable format
    @Override
    public String toString() {
        return "Name=" + name + ", studentId=" + studentId + ", department=" + department ;
    }

    // 2. Compare based on studentId
    public int compareTo(Student other) {
        return Integer.compare(this.studentId, other.studentId);
    }

    // 3. Hash code based on studentId
    @Override
    public int hashCode() {
        return Integer.hashCode(studentId);
    }

    // Optional: getter for studentId
    public int getStudentId() {
        return studentId;
    }
}
