package com.klu;

public class Student {
    private int studentId;
    private String name;
    private String course;
    private String year;

    // Default constructor
    public Student() {
    }

    // Constructor for Constructor Injection
    public Student(int studentId, String name, String course, String year) {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.year = year;
    }

    // Setters for Setter Injection
    public void setCourse(String course) {
        this.course = course;
    }

    public void setYear(String year) {
        this.year = year;
    }

    // Other getters and setters (optional, but good practice)
    public int getStudentId() {
        return studentId;
    }
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getCourse() {
        return course;
    }
    public String getYear() {
        return year;
    }

    @Override
    public String toString() {
        return "Student [studentId=" + studentId + ", name=" + name + ", course=" + course + ", year=" + year + "]";
    }
}
