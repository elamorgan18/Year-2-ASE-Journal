package uk.ac.cf.spring.ase_journal_project.entry.driven;

import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import uk.ac.cf.spring.ase_journal_project.entry.ConfidenceEnum;
import uk.ac.cf.spring.ase_journal_project.entry.core.Entry;
import uk.ac.cf.spring.ase_journal_project.entry.ModuleEnum;
import uk.ac.cf.spring.ase_journal_project.entry.WeekEnum;
import uk.ac.cf.spring.ase_journal_project.entry.core.EntryRepository;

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
                    ConfidenceEnum.valueOf(rs.getString("confidence"))
            );
            entry.setId(rs.getLong("id"));
            entry.setDateCreated(rs.getTimestamp("date_created").toLocalDateTime());

            return entry;
        };
    }

    @Override
    public void save(Entry entry) {
        String sql = """
            INSERT INTO entry (title, module, week, content, questions, date_created, confidence)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;
        jdbc.update(sql,
                entry.getTitle(),
                entry.getModule().name(),
                entry.getWeek().name(),
                entry.getContent(),
                entry.getQuestions(),
                LocalDateTime.now(),
                entry.getConfidence().name());
    }

    @Override
    public void update(Long id, Entry entry) {
        String sql =
            "update entry set title = ?, module = ?, week = ?, content = ?, questions = ?, date_created = ?, confidence = ? where id = ?";
        jdbc.update(sql,
                entry.getTitle(),
                entry.getModule().name(),
                entry.getWeek().name(),
                entry.getContent(),
                entry.getQuestions(),
                LocalDateTime.now(),
                entry.getConfidence().name(),
                id);
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM entry WHERE id = ?";
        jdbc.update(sql, id);
    }

    @Override
    public List<Entry> findAll() {
        String sql = "SELECT * FROM entry ORDER BY date_created DESC";
        return jdbc.query(sql, entryMapper);
    }

    @Override
    public Entry findById(Long id) {
        String sql = "SELECT * FROM entry WHERE id = ?";
        return jdbc.queryForObject(sql, entryMapper, id);
    }
}

