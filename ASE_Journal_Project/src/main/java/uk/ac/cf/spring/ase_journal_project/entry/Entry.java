package uk.ac.cf.spring.ase_journal_project.entry;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Data
public class Entry {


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
    @Size(min = 3, message = "{entry.content.sizeSmall}")
    @Size(max = 2000, message = "{entry.content.sizeBig}")
    private final String content;

    @NotBlank(message = "{entry.questions.required}")
    @Size(min = 3, message = "{entry.questions.sizeSmall}")
    @Size(max = 100, message = "{entry.questions.sizeBig}")
    private final String questions;


    private LocalDateTime dateCreated = LocalDateTime.now();


    @NotNull(message = "{entry.confidence.required}")
    private final ConfidenceEnum confidence;

    private Long userId;

    private boolean deleted;

    //Constructor
    public Entry(Long id, String title, ModuleEnum module, WeekEnum week, String content, String questions, ConfidenceEnum confidence, Long userId, boolean deleted) {
        this.id = id;
        this.title = title;
        this.module = module;
        this.week = week;
        this.content = content;
        this.questions = questions;
        this.confidence = confidence;
        this.userId = userId;
        this.deleted = deleted;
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


