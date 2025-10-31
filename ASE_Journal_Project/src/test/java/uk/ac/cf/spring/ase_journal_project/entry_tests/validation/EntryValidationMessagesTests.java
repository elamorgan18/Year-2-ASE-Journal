package uk.ac.cf.spring.ase_journal_project.entry_tests.validation;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import uk.ac.cf.spring.ase_journal_project.entry.ConfidenceEnum;
import uk.ac.cf.spring.ase_journal_project.entry.core.Entry;
import uk.ac.cf.spring.ase_journal_project.entry.ModuleEnum;
import uk.ac.cf.spring.ase_journal_project.entry.WeekEnum;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class EntryValidationMessagesTests {

    @Autowired
    private Validator validator;

    // Testing missing title with everything else entered
    @Test
    void testMissingTitleTriggersResolvedMessage() {

        Entry entry = new Entry(1L,"", ModuleEnum.AGILE_PROJECT_MANAGEMENT, WeekEnum.WEEK_1, "Test content", "Test questions", ConfidenceEnum.HIGH);

        Set<ConstraintViolation<Entry>> violations = validator.validate(entry);

        assertFalse(violations.isEmpty());

        violations.forEach(v -> System.out.println(v.getPropertyPath() + ": " + v.getMessage()));

        assertTrue(violations.stream()
                .anyMatch(v -> v.getMessage().equals("Title is required")));
    }

    //Testing every validation - using a helper to create valid entry

    private Entry validEntry() {
        return new Entry(1L,"Entry Title ", ModuleEnum.AGILE_PROJECT_MANAGEMENT, WeekEnum.WEEK_1, "Test content", "Test questions", ConfidenceEnum.HIGH);
    }


    //Title too long
    @Test
    void testTitleTooLong() {

        Entry entry = new Entry(1L, "A".repeat(51), ModuleEnum.AGILE_PROJECT_MANAGEMENT, WeekEnum.WEEK_1, "Test content", "Test questions", ConfidenceEnum.HIGH);

        Set<ConstraintViolation<Entry>> violations = validator.validate(entry);
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Title cannot exceed 50 characters")));
    }

    //Title too long
    @Test
    void testTitleTooShort() {

        Entry entry = new Entry(1L, "A".repeat(2), ModuleEnum.AGILE_PROJECT_MANAGEMENT, WeekEnum.WEEK_1, "Test content", "Test questions", ConfidenceEnum.HIGH);

        Set<ConstraintViolation<Entry>> violations = validator.validate(entry);
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Title must be more than 3 characters")));
    }

    //Missing module
    @Test
    void testMissingModule() {

        Entry entry = new Entry(1L, "Valid title", null, WeekEnum.WEEK_1, "Test content", "Test questions", ConfidenceEnum.HIGH);

        Set<ConstraintViolation<Entry>> violations = validator.validate(entry);
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Module selection is required")));
    }

    //Missing Week
    @Test
    void testMissingWeek() {

        Entry entry = new Entry(1L, "Valid title", ModuleEnum.COMMERCIAL_APPLICATIONS_WITH_JAVA, null, "Test content", "Test questions", ConfidenceEnum.HIGH);

        Set<ConstraintViolation<Entry>> violations = validator.validate(entry);
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Week selection is required")));
    }

    // Missing content
    @Test
    void testMissingContent() {

        Entry entry = new Entry(1L, "Valid title", ModuleEnum.COMMERCIAL_APPLICATIONS_WITH_JAVA, WeekEnum.WEEK_1, "", "Test questions", ConfidenceEnum.HIGH);

        Set<ConstraintViolation<Entry>> violations = validator.validate(entry);
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Content cannot be empty")));
    }

    // Content too long
    @Test
    void testContentTooLong() {

        Entry entry = new Entry(1L, "Valid title", ModuleEnum.COMMERCIAL_APPLICATIONS_WITH_JAVA, WeekEnum.WEEK_1, "A".repeat(2001), "Test questions", ConfidenceEnum.HIGH);

        Set<ConstraintViolation<Entry>> violations = validator.validate(entry);
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Content cannot exceed 2000 characters")));
    }

    // Content too short
    @Test
    void testContentTooShort() {

        Entry entry = new Entry(1L, "Valid title", ModuleEnum.COMMERCIAL_APPLICATIONS_WITH_JAVA, WeekEnum.WEEK_1, "A".repeat(2), "Test questions", ConfidenceEnum.HIGH);

        Set<ConstraintViolation<Entry>> violations = validator.validate(entry);
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Content must be more than 3 characters")));
    }

    @Test
    void testMissingQuestions() {

        Entry entry = new Entry(1L, "Valid title", ModuleEnum.COMMERCIAL_APPLICATIONS_WITH_JAVA, WeekEnum.WEEK_1, "Valid content", "", ConfidenceEnum.HIGH);

        Set<ConstraintViolation<Entry>> violations = validator.validate(entry);
        assertTrue(violations.stream()
                .anyMatch(v -> v.getMessage().equals("Questions cannot be empty")));
    }

    @Test
    void testQuestionsTooLong() {

        Entry entry = new Entry(1L, "Valid title", ModuleEnum.COMMERCIAL_APPLICATIONS_WITH_JAVA, WeekEnum.WEEK_1, "Valid content", "A".repeat(101), ConfidenceEnum.HIGH);

        Set<ConstraintViolation<Entry>> violations = validator.validate(entry);
        assertTrue(violations.stream()
                .anyMatch(v -> v.getMessage().equals("Questions cannot exceed 100 characters")));
    }

    @Test
    void testQuestionsTooShort() {

        Entry entry = new Entry(1L, "Valid title", ModuleEnum.COMMERCIAL_APPLICATIONS_WITH_JAVA, WeekEnum.WEEK_1, "Valid content", "A".repeat(2), ConfidenceEnum.HIGH);

        Set<ConstraintViolation<Entry>> violations = validator.validate(entry);
        assertTrue(violations.stream()
                .anyMatch(v -> v.getMessage().equals("Questions must be more than 3 characters")));
    }


    //Missing confidence
    @Test
    void testMissingConfidence() {

        Entry entry = new Entry(1L, "Valid title", ModuleEnum.COMMERCIAL_APPLICATIONS_WITH_JAVA, WeekEnum.WEEK_1, "Valid content", "Valid question", null);

        Set<ConstraintViolation<Entry>> violations = validator.validate(entry);
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().equals("Please select your confidence level for this entry")));
    }



}