package uk.ac.cf.spring.ase_journal_project.entry;

public enum WeekEnum {

    WEEK_1("Week 1"),
    WEEK_2("Week 2"),
    WEEK_3("Week 3"),
    WEEK_4("Week 4"),
    WEEK_5("Week 5"),
    WEEK_6("Week 6"),
    WEEK_7("Week 7"),
    WEEK_8("Week 8"),
    WEEK_9("Week 9"),
    WEEK_10("Week 10"),
    WEEK_11("Week 11"),
    WEEK_12("Week 12");

    private final String description;

    WeekEnum(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
