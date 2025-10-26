import app.InvalidTeamMembersCountException;
import app.Program;
import app.Student;
import app.Team;

import java.time.LocalDateTime;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /*try {
            b();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + ", " + Arrays.toString(e.getStackTrace()));
        } finally {
            System.out.println("отправили сообщение начальнику");
        }*/

        /*ValidationUtils utils = new ValidationUtils();
        utils.canBuyAlcohol(18);*/

//        boolean res = ValidationUtils.canBuyAlcohol(18);


        Program program = new Program("пупупупупупу", new String[]{"test1"});
        Student[] students = new Student[]{
                new Student("Миша", "М8О-301Б-23", 3, 22, new String[]{
                        "React", "JS", "Java"
                }),
                new Student("Ваня", "М8О-407Б-22", 4, 21, new String[]{
                        "React", "JS", "Java", "Самолеты", "Kotlin"
                })
        };
        Team team = null;
        try {
            team = new Team("веселые фиксики",
                    students,
                    "пупу папа",
                    "платформа дпп", program
            );
        } catch (InvalidTeamMembersCountException exception) {
            System.out.println(exception.getMessage());
//            System.exit(0);
        }

        System.out.println(team.getTeamAndMembersInfo());

        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println(dateTime);
        LocalDateTime localDateTime = dateTime.plusDays(1);
        System.out.println(localDateTime);
        System.out.println(localDateTime.getMinute());

        System.out.println(localDateTime.isAfter(dateTime));
        System.out.println(localDateTime.isBefore(dateTime));
        System.out.println(localDateTime.isEqual(dateTime));

//        LocalDate;
    }
//
//    public static void b() throws Exception {
//        throw new Exception("пупу");
//    }
}