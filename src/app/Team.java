package app;

import java.util.Arrays;

public class Team {
    private String name;
    private Student[] members;
    private String description;
    private String projectTopic;
    private Program program;

    public Team(String name, Student[] members, String description, String projectTopic, Program program) {
        TeamValidator.validateMembers(members, name);

        this.name = name;
        this.members = members;
        this.description = description;
        this.projectTopic = projectTopic;
        this.program = program;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Student[] getMembers() {
        return members;
    }

    public void setMembers(Student[] members) {
        TeamValidator.validateMembers(members, name);

        this.members = members;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getProjectTopic() {
        return projectTopic;
    }

    public void setProjectTopic(String projectTopic) {
        this.projectTopic = projectTopic;
    }

    public Program getProgram() {
        return program;
    }

    public void setProgram(Program program) {
        this.program = program;
    }

    public String getTeamAndMembersInfo() {
        StringBuilder sb = new StringBuilder("TeamTitle = ");
        sb.append(name);
        sb.append("\n");
        for (Student student : members) {
            sb.append(student.getName());
            sb.append(" ");
            sb.append(student.getAge());
            sb.append(" ");
            sb.append("Скиллы: ");
            sb.append(Arrays.toString(student.getSkills()));
            sb.append("\n");
        }
        sb.append("Program=");
        sb.append(program.getName());
        sb.append("\n");
        sb.append("ProjectTopic=");
        sb.append(projectTopic);

        return sb.toString();
    }
}
