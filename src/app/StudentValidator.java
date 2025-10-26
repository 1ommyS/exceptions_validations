package app;

public class StudentValidator {
    public static void validateCourseNumber(int courseNumber, String studentName) {
        if (courseNumber > 4 || courseNumber <= 0)
            throw new InvalidStudentInfoParamsException(studentName);
    }

    public static void validateAge(int age, String studentName) {
        if (age <= 17)
            throw new InvalidStudentInfoParamsException(studentName);
    }

    public static void validateParams(int courseNumber, int age, String studentName) {
        validateCourseNumber(courseNumber, studentName);
        validateAge(age, studentName);
    }
}
