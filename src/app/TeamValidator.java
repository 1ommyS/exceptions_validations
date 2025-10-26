package app;

public class TeamValidator {
    public static void validateMembers(Student[] students, String teamName) {
        int counter = 0;
        for (int i = 0; i < students.length; i++) {
            var student = students[i];

            if (student != null) {
                counter++;
            }
        }

        if (counter > 10) throw new InvalidTeamMembersCountException(teamName);
    }
}
