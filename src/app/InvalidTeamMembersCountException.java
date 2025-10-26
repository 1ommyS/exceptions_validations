package app;

public class InvalidTeamMembersCountException extends RuntimeException {
    public InvalidTeamMembersCountException(String teamName) {
        super("Invalid team members count: " + teamName);
    }
}
