package uk.ac.cf.spring.ase_journal_project.entry.core;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Setter;
import uk.ac.cf.spring.ase_journal_project.entry.ConfidenceEnum;
import uk.ac.cf.spring.ase_journal_project.entry.ModuleEnum;
import uk.ac.cf.spring.ase_journal_project.entry.WeekEnum;

import java.time.LocalDateTime;

public class Entry {

    @Setter
    private Long id;

    @NotBlank(message ="{entry.title.required}")
    @Size(min = 3, message = "{entry.title.sizeSmall}")
    @Size(max = 50, message = "{entry.title.sizeBig}")
    private final String title;

    @NotNull(message = "{entry.module.required}")
    private final ModuleEnum module;

    @NotNull(message = "{entry.week.required}")
    private final WeekEnum week;

    @NotBlank(message = "{entry.content.required}")
    @Size(max = 2000, message = "{entry.content.size}")
    private final String content;

    @NotBlank(message = "{entry.questions.required}")
    @Size(min = 3, message = "{entry.questions.sizeSmall}")
    @Size(max = 100, message = "{entry.questions.sizeBig}")
    private final String questions;

    @Setter
    private LocalDateTime dateCreated = LocalDateTime.now();

    @NotNull(message = "{entry.confidence.required}")
    private final ConfidenceEnum confidence;

    //Constructor

    public Entry(Long id, String title, ModuleEnum module, WeekEnum week, String content, String questions, ConfidenceEnum confidence) {
        this.id = id;
        this.title = title;
        this.module = module;
        this.week = week;
        this.content = content;
        this.questions = questions;
        this.confidence = confidence;
    }

    //ID's
    public Long getId() {
        return id;
    }

    //Titles
    public String getTitle() {
        return title;
    }


    //Module
    public ModuleEnum getModule() {
        return module;
    }


    //Week
    public WeekEnum getWeek() {
        return week;
    }


    //Content
    public String getContent() {
        return content;
    }


    //Questions
    public String getQuestions() { return questions; }


    //Date
    public LocalDateTime getDateCreated() {
        return dateCreated;
    }


    //Confidence
    public ConfidenceEnum getConfidence() {
        return confidence;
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
