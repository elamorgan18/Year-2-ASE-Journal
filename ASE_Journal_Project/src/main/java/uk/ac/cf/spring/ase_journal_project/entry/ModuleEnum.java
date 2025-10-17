package uk.ac.cf.spring.ase_journal_project.entry;

public enum ModuleEnum {

    AGILE_PROJECT_MANAGEMENT("Agile Project Management"),
    CYBER_SECURITY("Cyber Security"),
    COMMERCIAL_APPLICATIONS_WITH_JAVA("Commercial Applications with Java");

    private final String description;

    ModuleEnum(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
