package uk.ac.cf.spring.ase_journal_project.entry;

public enum ConfidenceEnum {
    VERY_LOW(1, "Very low"),
    LOW(2, "Low"),
    MEDIUM(3, "Medium"),
    HIGH(4, "High"),
    VERY_HIGH(5, "Very High");

    private final int level;
    private final String description;

    ConfidenceEnum(int level, String description) {
        this.level = level;
        this.description = description;
    }

    public int getLevel() {
        return level;
    }

    public String getDescription() { return description; }

    public static ConfidenceEnum fromLevel(int level) {
        for (ConfidenceEnum c : ConfidenceEnum.values()) {
            if (c.level == level) {
                return c;
            }
        }
        throw new IllegalArgumentException("Invalid confidence level: " + level);
    }
}

