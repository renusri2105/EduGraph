package models;

public class Assessment {

    private int assessmentId;
    private int studentId;
    private int courseId;

    private String assessmentType;

    private double score;

    // Constructor
    public Assessment(
            int assessmentId,
            int studentId,
            int courseId,
            String assessmentType,
            double score) {

        this.assessmentId =
                assessmentId;

        this.studentId =
                studentId;

        this.courseId =
                courseId;

        this.assessmentType =
                assessmentType;

        this.score = score;
    }

    // Getters
    public int getAssessmentId() {
        return assessmentId;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getAssessmentType() {
        return assessmentType;
    }

    public double getScore() {
        return score;
    }

    // Performance Grade
    public String getGrade() {

        if(score >= 90) {
            return "A+";
        }

        else if(score >= 75) {
            return "A";
        }

        else if(score >= 60) {
            return "B";
        }

        else if(score >= 40) {
            return "C";
        }

        else {
            return "Fail";
        }
    }

    // Analytics
    public String getPerformance() {

        if(score >= 85) {
            return "Excellent";
        }

        else if(score >= 70) {
            return "Good";
        }

        else if(score >= 50) {
            return "Average";
        }

        else {
            return "Poor";
        }
    }

    @Override
    public String toString() {

        return
        "\n======================" +
        "\nAssessment ID : "
        + assessmentId +

        "\nStudent ID : "
        + studentId +

        "\nCourse ID : "
        + courseId +

        "\nAssessment Type : "
        + assessmentType +

        "\nScore : "
        + score +

        "\nGrade : "
        + getGrade() +

        "\nPerformance : "
        + getPerformance() +

        "\n======================";
    }
}