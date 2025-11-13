package uk.ac.cf.spring.ase_journal_project.entry;

import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public class EntryRepositoryImpl implements EntryRepository {

    private final JdbcTemplate jdbc;
    private RowMapper<Entry> entryMapper;

    public EntryRepositoryImpl(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        setEntryMapper();
    }


    private void setEntryMapper() {
        entryMapper = (ResultSet rs, int i) -> {
            Entry entry = new Entry(
                    (long) i,
                    rs.getString("title"),
                    ModuleEnum.valueOf(rs.getString("module")),
                    WeekEnum.valueOf(rs.getString("week")),
                    rs.getString("content"),
                    rs.getString("questions"),
                    ConfidenceEnum.valueOf(rs.getString("confidence")),
                    rs.getLong("user_id"),
                    rs.getBoolean("deleted")
            );
            entry.setId(rs.getLong("id"));
            entry.setDateCreated(rs.getTimestamp("date_created").toLocalDateTime());

            return entry;
        };
    }

    public List<Entry> findAllByUserId(Long userId) {
        String sql = "SELECT * FROM entry WHERE user_id = ? AND deleted = FALSE ORDER BY date_created DESC";
        return jdbc.query(sql, entryMapper, userId);
    }

    @Override
    public void save(Entry entry) {
        String sql = """
            INSERT INTO entry (title, module, week, content, questions, date_created, confidence, user_id, deleted)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;
        jdbc.update(sql,
                entry.getTitle(),
                entry.getModule().name(),
                entry.getWeek().name(),
                entry.getContent(),
                entry.getQuestions(),
                entry.getDateCreated(),
                entry.getConfidence().name(),
                entry.getUserId(),
                entry.isDeleted());
    }

    @Override
    public void update(Long id, Entry entry) {
        String sql = """
        UPDATE entry SET title = ?, module = ?, week = ?, content = ?, questions = ?, date_created = ?, confidence = ?, deleted = ?
        WHERE id = ?
        """;

        jdbc.update(sql,
                entry.getTitle(),
                entry.getModule().name(),
                entry.getWeek().name(),
                entry.getContent(),
                entry.getQuestions(),
                LocalDateTime.now(),
                entry.getConfidence().name(),
                entry.isDeleted(),
                id);
    }


    @Override
    public void delete(Long id) {
        String sql = "UPDATE entry SET deleted = TRUE WHERE id = ?";
        jdbc.update(sql, id);
    }

    @Override
    public List<Entry> findAll() {
        String sql = "SELECT * FROM entry WHERE deleted = FALSE ORDER BY date_created DESC";
        return jdbc.query(sql, entryMapper);
    }

    @Override
    public Entry findById(Long id) {
        String sql = "SELECT * FROM entry WHERE id = ? AND deleted = FALSE";
        try {
            return jdbc.queryForObject(sql, entryMapper, id);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public List<Entry> findAllByModuleAndUserId(ModuleEnum module, Long userId) {
        String sql = """
                SELECT * FROM entry WHERE module = ? AND user_id = ? AND deleted = FALSE ORDER BY date_created DESC
                """;
        return jdbc.query(sql, entryMapper, module.name(), userId);
    }

    public Entry findByIdIncludingDeleted(Long id) {
        String sql = "SELECT * FROM entry WHERE id = ?";
        return jdbc.queryForObject(sql, entryMapper, id);
    }

}

