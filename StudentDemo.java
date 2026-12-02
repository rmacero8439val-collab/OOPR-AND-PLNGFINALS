package com.mycompany.mavenproject2;
abstract class Student {
    private String studentId;
    private String name;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }
    public String getStudentId() {
        return studentId;
    }
    public String getName() {
        return name;
    }
    public abstract double calculateGrade();
}
class LectureStudent extends Student {
    private double quizScore;
    private double examScore;

    public LectureStudent(String studentId, String name, double quizScore, double examScore) {
        super(studentId, name);
        this.quizScore = quizScore;
        this.examScore = examScore;
    }

    @Override
    public double calculateGrade() {
        return (quizScore * 0.40) + (examScore * 0.60);
    }
    @Override
    public String toString() {
        return String.format("%s | %s | %.2f (quiz %.0f, exam %.0f)",
                getStudentId(), getName(), calculateGrade(), quizScore, examScore);
    }
}
class LabStudent extends Student {
    private double activityScore;
    private double practicalScore;

    public LabStudent(String studentId, String name, double activityScore, double practicalScore) {
        super(studentId, name);
        this.activityScore = activityScore;
        this.practicalScore = practicalScore;
    }
    @Override
    public double calculateGrade() {
        return (activityScore * 0.50) + (practicalScore * 0.50);
    }
    @Override
    public String toString() {
        return String.format("%s | %s | %.2f (activity %.0f, practical %.0f)",
                getStudentId(), getName(), calculateGrade(), activityScore, practicalScore);
    }
}
public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new LectureStudent("S101", "Mia", 80, 90);
        Student s2 = new LabStudent("S102", "Leo", 85, 95);

        System.out.println(s1);
        System.out.println(s2);
    }
}
