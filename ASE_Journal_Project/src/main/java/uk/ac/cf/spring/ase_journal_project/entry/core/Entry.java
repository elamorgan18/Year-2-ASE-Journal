package uk.ac.cf.spring.ase_journal_project.entry.core;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import uk.ac.cf.spring.ase_journal_project.entry.ConfidenceEnum;
import uk.ac.cf.spring.ase_journal_project.entry.ModuleEnum;
import uk.ac.cf.spring.ase_journal_project.entry.WeekEnum;

import java.time.LocalDateTime;

@Data
public class Entry {

    @Getter
    @Setter
    private Long id;

    @Getter
    @NotBlank(message ="{entry.title.required}")
    @Size(min = 3, message = "{entry.title.sizeSmall}")
    @Size(max = 50, message = "{entry.title.sizeBig}")
    private final String title;

    @Getter
    @NotNull(message = "{entry.module.required}")
    private final ModuleEnum module;

    @Getter
    @NotNull(message = "{entry.week.required}")
    private final WeekEnum week;

    @Getter
    @NotBlank(message = "{entry.content.required}")
    @Size(min = 3, message = "{entry.content.sizeSmall}")
    @Size(max = 2000, message = "{entry.content.sizeBig}")
    private final String content;

    @Getter
    @NotBlank(message = "{entry.questions.required}")
    @Size(min = 3, message = "{entry.questions.sizeSmall}")
    @Size(max = 100, message = "{entry.questions.sizeBig}")
    private final String questions;

    @Getter
    @Setter
    private LocalDateTime dateCreated = LocalDateTime.now();

    @Getter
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


