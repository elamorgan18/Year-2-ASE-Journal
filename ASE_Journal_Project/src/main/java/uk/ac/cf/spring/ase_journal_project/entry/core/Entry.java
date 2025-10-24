package uk.ac.cf.spring.ase_journal_project.entry.core;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import uk.ac.cf.spring.ase_journal_project.entry.ConfidenceEnum;
import uk.ac.cf.spring.ase_journal_project.entry.ModuleEnum;
import uk.ac.cf.spring.ase_journal_project.entry.WeekEnum;

import java.time.LocalDateTime;

public class Entry {

    private Long id;

    @NotBlank(message ="{entry.title.required}")
    @Size(min = 3, message = "{entry.title.sizeSmall}")
    @Size(max = 50, message = "{entry.title.sizeBig}")
    private String title;

    @NotNull(message = "{entry.module.required}")
    private ModuleEnum module;

    @NotNull(message = "{entry.week.required}")
    private WeekEnum week;

    @NotBlank(message = "{entry.content.required}")
    @Size(max = 2000, message = "{entry.content.size}")
    private String content;

    @NotBlank(message = "{entry.questions.required}")
    @Size(min = 3, message = "{entry.questions.sizeSmall}")
    @Size(max = 100, message = "{entry.questions.sizeBig}")
    private String questions;

    private LocalDateTime dateCreated = LocalDateTime.now();

    @NotNull(message = "{entry.confidence.required}")
    private ConfidenceEnum confidence;

    //ID's
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    //Titles
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    //Module
    public ModuleEnum getModule() {
        return module;
    }
    public void setModule(ModuleEnum module) {
        this.module = module;
    }

    //Week
    public WeekEnum getWeek() {
        return week;
    }
    public void setWeek(WeekEnum week) {
        this.week = week;
    }

    //Content
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }

    //Questions
    public String getQuestions() { return questions; }
    public void setQuestions(String questions) { this.questions = questions; }

    //Date
    public LocalDateTime getDateCreated() {
        return dateCreated;
    }
    public void setDateCreated(LocalDateTime dateCreated) {
        this.dateCreated = dateCreated;
    }

    //Confidence
    public ConfidenceEnum getConfidence() {
        return confidence;
    }
    public void setConfidence(ConfidenceEnum confidence) {
        this.confidence = confidence;
    }


//Enum description getters
    public String getModuleDescription() {
        return module != null ? module.getDescription() : "";
    }

    public String getWeekDescription() {
        return week != null ? week.getDescription() : "";
    }

    public String getConfidenceDescription() {
        return confidence != null ? confidence.getDescription() : "";
    }



}
