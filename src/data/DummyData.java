package data;

import java.util.ArrayList;

import models.Assessment;
import models.Recommendation;

public class DummyData {

    // Assessment Data
    public static ArrayList<Assessment>
    getAssessmentList() {

        ArrayList<Assessment> assessments =
                new ArrayList<>();

        assessments.add(
                new Assessment(
                        1,
                        1,
                        1,
                        "Mid Exam",
                        87.0));

        assessments.add(
                new Assessment(
                        2,
                        2,
                        2,
                        "Assignment",
                        92.5));

        assessments.add(
                new Assessment(
                        3,
                        3,
                        3,
                        "Quiz",
                        80.0));

        return assessments;
    }

    // Recommendation Data
    public static ArrayList<Recommendation>
    getRecommendationList() {

        ArrayList<Recommendation>
                recommendations =
                new ArrayList<>();

        // Recommendation 1
        recommendations.add(
                new Recommendation(
                        "Renu Sri",
                        "Advanced Algorithms",
                        "Data Structures → Algorithms → AI"));

        // Recommendation 2
        recommendations.add(
                new Recommendation(
                        "Rahul",
                        "Machine Learning",
                        "Python → Data Science → ML"));

        // Recommendation 3
        recommendations.add(
                new Recommendation(
                        "Anjali",
                        "Web Development",
                        "HTML → CSS → JavaScript → React"));

        return recommendations;
    }
}