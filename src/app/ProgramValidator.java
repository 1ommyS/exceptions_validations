package app;

public class ProgramValidator {
    private static String[] AVAILABLE_GROUPS = {
            "test1",
            "test2"
    };

    //    groups  = ["test2", "test1"]
    public static void validateGroups(String[] groups) {
        for (String group : groups) {
            boolean found = false;
            for (String availableGroups : AVAILABLE_GROUPS) {
                if (availableGroups.equals(group)) {
                    found = true;
                    break;
                }
            }

            if (!found) throw new IllegalArgumentException("Invalid group: " + group);
        }
    }
}
