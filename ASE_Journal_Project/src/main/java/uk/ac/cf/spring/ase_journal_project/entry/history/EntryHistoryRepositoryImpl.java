package uk.ac.cf.spring.ase_journal_project.entry.history;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import uk.ac.cf.spring.ase_journal_project.entry.Entry;

import java.util.List;

@Repository
public class EntryHistoryRepositoryImpl {

    private final JdbcTemplate jdbcTemplate;

    public EntryHistoryRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public void saveEntryHistory(Entry entry) {
        String sql = """
            INSERT INTO entry_history (
                entry_id,
                title,
                module,
                week,
                content,
                questions,
                date_created,
                confidence,
                user_id
            )
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

        jdbcTemplate.update(sql,
                entry.getId(),
                entry.getTitle(),
                entry.getModule().name(),
                entry.getWeek().name(),
                entry.getContent(),
                entry.getQuestions(),
                entry.getDateCreated(),
                entry.getConfidence().name(),
                entry.getUserId()
        );
    }

}