package uk.ac.cf.spring.ase_journal_project.entry;

import lombok.Getter;

public enum ConfidenceEnum {
    VERY_LOW(1, "Very low"),
    LOW(2, "Low"),
    MEDIUM(3, "Medium"),
    HIGH(4, "High"),
    VERY_HIGH(5, "Very High");

    @Getter
    private final int level;
    @Getter
    private final String description;

    ConfidenceEnum(int level, String description) {
        this.level = level;
        this.description = description;
    }

}

