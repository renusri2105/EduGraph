package data;

import java.util.ArrayList;

import models.Course;

public class CourseData {

    public static ArrayList<Course>
    getCourseList() {

        ArrayList<Course> courses =
                new ArrayList<>();

        courses.add(
                new Course(
                        1,
                        "DATABASE MANAGEMENT SYSTEMS",
                        "Venkata Satya Vivek Tammineedi",
                        12,
                        4,
                        "Frontend & Backend",
                        "None"));

        courses.add(
                new Course(
                        2,
                        "FRONT END WEB DEVELOPMENT (EPAM)",
                        "Pavan Kumar Ande",
                        10,
                        5,
                        "HTML",
                        "CSS & JS"));

        courses.add(
                new Course(
                        3,
                        "DATA STRUCTURES",
                        "Siva Kumar Pathuri",
                        8,
                        3,
                        "OOP Concepts",
                        "Programming Basics"));

        courses.add(
                new Course(
                        4,
                        "JAVA FULL STACK DEVELOPMENT + MICROSERVICES",
                        "YENGALA AMARAIAH & Bikram Kumar Basaba",
                        9,
                        4,
                        "SQL and Normalization",
                        "None"));

        return courses;
    }
}