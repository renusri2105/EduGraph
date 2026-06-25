package services;

import java.util.ArrayList;

import models.Student;
import data.StudentData;

public class StudentService {

    private static ArrayList<Student>
            students =
            StudentData.getStudentList();

    // Add Student
    public boolean addStudent(
            Student student) {

        // Check Unique ID
        for(Student s : students) {

            if(s.getStudentId()
                    == student.getStudentId()) {

                System.out.println(
                        "Student ID Already Exists");

                return false;
            }

            if(s.getStudentName()
                    .equalsIgnoreCase(
                            student.getStudentName())) {

                System.out.println(
                        "Student Name Already Exists");

                return false;
            }
        }

        students.add(student);

        System.out.println(
                "Student Added Successfully");

        return true;
    }

    // Search Student By ID
    public Student searchStudent(
            int studentId) {

        for(Student student :
                students) {

            if(student.getStudentId()
                    == studentId) {

                return student;
            }
        }

        return null;
    }

    // Delete Student
    public void deleteStudent(
            int studentId) {

        Student student =
                searchStudent(studentId);

        if(student != null) {

            students.remove(student);

            System.out.println(
                    "Student Deleted");

        } else {

            System.out.println(
                    "Student Not Found");
        }
    }

    // Display Students
    public void displayStudents() {

        if(students.isEmpty()) {

            System.out.println(
                    "No Students Available");

            return;
        }

        for(Student student :
                students) {

            System.out.println(student);
        }
    }

    // Get All Students
    public ArrayList<Student>
    getStudents() {

        return students;
    }
}