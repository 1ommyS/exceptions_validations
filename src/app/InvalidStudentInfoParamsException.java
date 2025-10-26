package app;

public class CourseNumberInvalidException extends RuntimeException {
    private String nameOfStudent;

    public CourseNumberInvalidException(String nameOfStudent) {
        super("Передан некорректный курс для студента " + nameOfStudent);
    }


}
