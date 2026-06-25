package models;

public class Course {

    private int courseId;
    private String courseName;
    private String FacultyName;;
    private int duration;
    private int difficultyLevel;

    // NEW FEATURES
    private String module;
    private String prerequisite;

    // Constructor
    public Course(int courseId,
                  String courseName,
                  String FacultyName,
                  int duration,
                  int difficultyLevel,
                  String module,
                  String prerequisite) {

        this.courseId = courseId;
        this.courseName = courseName;
        this.FacultyName = FacultyName;
        this.duration = duration;
        this.difficultyLevel =
                difficultyLevel;

        this.module = module;
        this.prerequisite =
                prerequisite;
    }

    // Getters
    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getFacultyName() {
        return FacultyName;
    }

    public int getDuration() {
        return duration;
    }

    public int getDifficultyLevel() {
        return difficultyLevel;
    }

    public String getModule() {
        return module;
    }

    public String getPrerequisite() {
        return prerequisite;
    }

    // Setters
    public void setDifficultyLevel(
            int difficultyLevel) {

        this.difficultyLevel =
                difficultyLevel;
    }

    public void setModule(
            String module) {

        this.module = module;
    }

    public void setPrerequisite(
            String prerequisite) {

        this.prerequisite =
                prerequisite;
    }

    @Override
    public String toString() {

        return
        "\n======================" +
        "\nCourse ID : " + courseId +
        "\nCourse Name : " + courseName +
        "\nFacultyName : " + FacultyName +
        "\nDuration : " + duration +
        "\nDifficulty Level : "
                + difficultyLevel +
        "\nModule : " + module +
        "\nPrerequisite : "
                + prerequisite +
        "\n======================";
    }
}