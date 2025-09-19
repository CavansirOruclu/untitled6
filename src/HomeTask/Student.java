package HomeTask;

import java.util.HashMap;
import java.util.Map;

public class Student {
    int studentID;
    String fullName;
    Map<String, Integer> grades;

    public Student(int studentID, String fullName) {
        this.studentID = studentID;
        this.fullName = fullName;
        this.grades = new HashMap<>();
        System.out.println("asad");
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Map<String, Integer> getGrades() {
        return grades;
    }

    public void setGrades(Map<String, Integer> grades) {
        this.grades = grades;
    }

    public void addGrade(String subject, int grade) {
        grades.put(subject, grade);
    }


    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (int g : grades.values()) {
            sum += g;
        }
        return (double) sum / grades.size();
    }

    public Integer getStudentId() {
        return null;
    }
}



