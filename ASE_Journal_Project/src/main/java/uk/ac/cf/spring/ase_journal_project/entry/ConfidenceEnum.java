package uk.ac.cf.spring.ase_journal_project.entry;

public enum ConfidenceEnum {
    VERY_LOW(1),
    LOW(2),
    MEDIUM(3),
    HIGH(4),
    VERY_HIGH(5);

    private final int level;

    ConfidenceEnum(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    }

    public static ConfidenceEnum fromLevel(int level) {
        for (ConfidenceEnum c : ConfidenceEnum.values()) {
            if (c.level == level) {
                return c;
            }
        }
        throw new IllegalArgumentException("Invalid confidence level: " + level);
    }
}

