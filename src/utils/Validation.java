package utils;

public class Validation {

    // Validate Name
    public static boolean isValidName(
            String name) {

        return name.matches("[a-zA-Z ]+");
    }

    // Validate Age
    public static boolean isValidAge(
            int age) {

        return age >= 16 && age <= 100;
    }

    // Validate Marks
    public static boolean isValidMarks(
            double marks) {

        return marks >= 0 && marks <= 100;
    }

    // Validate Course Name
    public static boolean isValidCourse(
            String course) {

        return course.length() >= 3;
    }

    // Validate Difficulty Level
    public static boolean isValidDifficulty(
            int difficulty) {

        return difficulty >= 1
                && difficulty <= 5;
    }

 // Validate Login
    public static boolean validateLogin(
            String username,
            String password) {

    	return !username.isEmpty()
                && !password.isEmpty();
    	}
}