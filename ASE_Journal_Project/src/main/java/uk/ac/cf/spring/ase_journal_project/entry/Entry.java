package uk.ac.cf.spring.ase_journal_project.entry;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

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

}
