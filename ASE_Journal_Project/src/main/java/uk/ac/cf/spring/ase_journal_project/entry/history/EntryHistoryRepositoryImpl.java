package uk.ac.cf.spring.ase_journal_project.entry.history;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import uk.ac.cf.spring.ase_journal_project.entry.ConfidenceEnum;
import uk.ac.cf.spring.ase_journal_project.entry.Entry;
import uk.ac.cf.spring.ase_journal_project.entry.ModuleEnum;
import uk.ac.cf.spring.ase_journal_project.entry.WeekEnum;

import java.util.List;

@Repository
public class EntryHistoryRepositoryImpl implements EntryHistoryRepository {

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

    public List<Entry> findByEntryId(Long entryId) {
        String sql = "SELECT * FROM entry_history WHERE entry_id = ? ORDER BY archived_at DESC";

        return jdbcTemplate.query(sql, (rs, rowNum) -> new Entry(
                rs.getLong("entry_id"),
                rs.getString("title"),
                ModuleEnum.valueOf(rs.getString("module")),
                WeekEnum.valueOf(rs.getString("week")),
                rs.getString("content"),
                rs.getString("questions"),
                ConfidenceEnum.valueOf(rs.getString("confidence")),
                rs.getLong("user_id"),
                false
        ), entryId);
    }

    public Entry findHistoryByEntryId(Long historyId) {
        String sql = "SELECT * FROM entry_history WHERE entry_id = ?";

        List<Entry> results = jdbcTemplate.query(sql, (rs, rowNum) -> {
            Entry entry = new Entry(
                    rs.getLong("entry_id"),
                    rs.getString("title"),
                    ModuleEnum.valueOf(rs.getString("module")),
                    WeekEnum.valueOf(rs.getString("week")),
                    rs.getString("content"),
                    rs.getString("questions"),
                    ConfidenceEnum.valueOf(rs.getString("confidence")),
                    rs.getLong("user_id"),
                    rs.getBoolean("deleted")
            );

            entry.setDateCreated(rs.getTimestamp("archived_at").toLocalDateTime());
            return entry;
        }, historyId);

        return results.isEmpty() ? null : results.get(0);
    }

    public void update(Long id, Entry entry) {
        String sql = """
        UPDATE entry_history
        SET title = ?, module = ?, week = ?, content = ?, questions = ?, date_created = ?, confidence = ?, deleted = ?
        WHERE history_id = ?
    """;

        jdbcTemplate.update(sql,
                entry.getTitle(),
                entry.getModule().name(),
                entry.getWeek().name(),
                entry.getContent(),
                entry.getQuestions(),
                entry.getDateCreated(),
                entry.getConfidence().name(),
                entry.isDeleted(),
                id);
    }

}