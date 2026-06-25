package models;

public class Student {

    // Variables
    private int studentId;
    private String studentName;
    private int age;
    private String course;
    private double marks;

    // NEW VARIABLES
    private String performance;
    private double progress;

    // Constructor
    public Student(int studentId,
                   String studentName,
                   int age,
                   String course,
                   double marks) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.course = course;
        this.marks = marks;

        // Auto Calculate
        this.performance =
                calculatePerformance(marks);

        this.progress = marks;
    }

    // Performance Logic
    public String calculatePerformance(
            double marks) {

        if(marks >= 90) {

            return "Excellent";

        } else if(marks >= 75) {

            return "Good";

        } else if(marks >= 50) {

            return "Average";

        } else {

            return "Needs Improvement";
        }
    }

    // Getters
    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

    public double getMarks() {
        return marks;
    }

    // NEW GETTERS
    public String getPerformance() {
        return performance;
    }

    public double getProgress() {
        return progress;
    }

    // Setters
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setStudentName(
            String studentName) {

        this.studentName = studentName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setMarks(double marks) {

        this.marks = marks;

        // Update Performance Automatically
        this.performance =
                calculatePerformance(marks);

        this.progress = marks;
    }

    // Display Method
    public void displayStudent() {

        System.out.println(
                "Student ID : " + studentId);

        System.out.println(
                "Student Name : " + studentName);

        System.out.println(
                "Age : " + age);

        System.out.println(
                "Course : " + course);

        System.out.println(
                "Marks : " + marks);

        System.out.println(
                "Performance : " + performance);

        System.out.println(
                "Learning Progress : "
                        + progress + "%");
    }

    // toString Method
    @Override
    public String toString() {

        return
                "ID : " + studentId +
                "\nName : " + studentName +
                "\nAge : " + age +
                "\nCourse : " + course +
                "\nMarks : " + marks +
                "\nPerformance : "
                + performance +
                "\nLearning Progress : "
                + progress + "%";
    }
}