package services;

import java.util.ArrayList;

import models.Assessment;
import data.DummyData;

public class AssessmentService {

    private static
    ArrayList<Assessment>
            assessments =
            DummyData
            .getAssessmentList();

    // Add Assessment
    public void addAssessment(
            Assessment assessment) {

        assessments.add(assessment);
    }

    // Get Assessments
    public ArrayList<Assessment>
    getAssessments() {

        return assessments;
    }

    // Search Assessment
    public Assessment
    searchAssessment(
            int assessmentId) {

        for(Assessment a :
                assessments) {

            if(a.getAssessmentId()
                    == assessmentId) {

                return a;
            }
        }

        return null;
    }

    // Delete Assessment
    public void deleteAssessment(
            int assessmentId) {

        Assessment assessment =
                searchAssessment(
                        assessmentId);

        if(assessment != null) {

            assessments.remove(
                    assessment);
        }
    }
}