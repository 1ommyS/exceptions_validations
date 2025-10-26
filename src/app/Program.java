package app;

public class Program {
    private String name;
    private String[] groups;

    public Program(String name, String[] groups) {
        ProgramValidator.validateGroups(groups);
        this.name = name;
        this.groups = groups;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String[] getGroups() {
        return groups;
    }

    public void setGroups(String[] groups) {
        ProgramValidator.validateGroups(groups);
        this.groups = groups;
    }
}
