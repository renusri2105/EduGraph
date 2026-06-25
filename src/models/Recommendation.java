package models;

public class Recommendation {

    private String studentName;
    private String recommendedCourse;
    private String learningPath;

    // Constructor
    public Recommendation(
            String studentName,
            String recommendedCourse,
            String learningPath) {

        this.studentName =
                studentName;

        this.recommendedCourse =
                recommendedCourse;

        this.learningPath =
                learningPath;
    }

    // Getters
    public String getStudentName() {
        return studentName;
    }

    public String getRecommendedCourse() {
        return recommendedCourse;
    }

    public String getLearningPath() {
        return learningPath;
    }

    @Override
    public String toString() {

        return
        "\n===== COURSE RECOMMENDATION ====="
        + "\nStudent : " + studentName
        + "\nRecommended Course : "
        + recommendedCourse
        + "\nLearning Path : "
        + learningPath
        + "\n================================";
    }
}