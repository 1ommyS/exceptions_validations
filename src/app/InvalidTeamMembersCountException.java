package app;

public class InvalidTeamMembersCount extends RuntimeException {
    public InvalidTeamMembersCount(String teamName) {
        super("Invalid team members count: " + teamName);
    }
}
