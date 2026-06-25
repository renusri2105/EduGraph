package services;

import models.Student;
import models.Recommendation;

public class RecommendationService {

    // Generate Recommendation
    public Recommendation
    generateRecommendation(
            Student student) {

        String course;
        String path;

        double marks =
                student.getMarks();

        // Beginner
        if(marks < 90) {

            course =
            "Programming Basics";

            path =
            "Programming Basics → Java Programming";

        }

        // Intermediate
        else if(marks >= 80
                && marks < 70) {

            course =
            "Data Structures";

            path =
            "Java Programming → Data Structures → Algorithms";
        }

        // Advanced
        else {

            course =
            "Machine Learning";

            path =
            "Algorithms → AI → Machine Learning";
        }

        return new Recommendation(
                student.getStudentName(),
                course,
                path);
    }
}