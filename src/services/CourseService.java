package services;

import java.util.ArrayList;

import models.Course;
import data.CourseData;

public class CourseService {

    // LOAD PREDEFINED COURSES
    private static ArrayList<Course>
            courses =
            CourseData.getCourseList();

    //ADD COURSE
    public boolean addCourse(Course course) {

        for(Course c : courses) {

            // Unique Course ID
            if(c.getCourseId() ==
                    course.getCourseId()) {

                return false;
            }

            // Unique Faculty Name
            if(c.getFacultyName()
                    .equalsIgnoreCase(
                            course.getFacultyName())) {

                return false;
            }
        }

        courses.add(course);

        return true;
    }

    // Get Courses
    public ArrayList<Course>
    getCourses() {

        return courses;
    }

    // Search Course
    public Course searchCourse(
            int courseId) {

        for(Course course : courses) {

            if(course.getCourseId()
                    == courseId) {

                return course;
            }
        }

        return null;
    }

    // Delete Course
    public void deleteCourse(
            int courseId) {

        Course course =
                searchCourse(courseId);

        if(course != null) {

            courses.remove(course);
        }
    }
}