package app;

public class InvalidStudentInfoParamsException extends RuntimeException {

    public InvalidStudentInfoParamsException(String nameOfStudent) {
        super("Передан некорректная информация о параметрах студента " + nameOfStudent);
    }
}
