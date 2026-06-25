package data;

import java.util.ArrayList;

import models.Student;

public class StudentData {

    public static ArrayList<Student> getStudentList() {

        ArrayList<Student> students =
                new ArrayList<>();

        students.add(
                new Student(
                        1,
                        "Rahimullah",
                        20,
                        "Data Structures",
                        88.5));

        students.add(
                new Student(
                        2,
                        "Yaswanth",
                        21,
                        "Algorithms",
                        91.0));

        students.add(
                new Student(
                        3,
                        "Kushal kumar",
                        22,
                        "Java Programming",
                        85.0));

        students.add(
                new Student(
                        4,
                        "Varsha",
                        20,
                        "Database Systems",
                        95.0));

        return students;
    }
}