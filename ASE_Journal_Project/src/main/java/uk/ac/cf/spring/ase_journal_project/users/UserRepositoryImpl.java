package uk.ac.cf.spring.ase_journal_project.users;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;


@Repository
public class UserRepositoryImpl implements UserRepository {

    private final JdbcTemplate jdbc;
    private final RowMapper<User> userMapper;

    public UserRepositoryImpl(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.userMapper = setUserMapper();
    }

    private RowMapper<User> setUserMapper() {
        return (rs, rowNum) -> {
            User user = new User();
            user.setId(rs.getLong("id"));
            user.setUsername(rs.getString("username"));
            user.setPassword(rs.getString("password"));
            user.setFullName(rs.getString("full_name"));
            user.setEnabled(rs.getBoolean("enabled"));
            return user;
        };
    }

    @Override
    public User save(User user) {
        String sql = """
                INSERT INTO users (username, password, full_name, enabled)
                VALUES (?, ?, ?, ?)
                """;
        jdbc.update(sql,
                user.getUsername(),
                user.getPassword(),
                user.getFullName(),
                user.isEnabled());

        return user;
    }

}
