package uk.ac.cf.spring.ase_journal_project.users;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;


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
            user.setEmail(rs.getString("email"));
            user.setEnabled(rs.getBoolean("enabled"));
            return user;
        };
    }

    @Override
    public List<User> findAllUsers() {
        String sql = """
                SELECT id, username, password, full_name, email, enabled FROM users
                WHERE id NOT IN (SELECT user_id FROM users_roles WHERE role_id = 2)
                ORDER BY id ASC
                """;
        return jdbc.query(sql, userMapper);
    }

    public Long findIdByUsername(String username) {
        String sql = """
                SELECT id FROM users WHERE username = ?
                """;
        return jdbc.queryForObject(sql, Long.class, username);
    }


    @Override
    public void save(User user) {
        String sql = """
                INSERT INTO users (username, password, full_name, email, enabled)
                VALUES (?, ?, ?, ?, ?)
                """;
        jdbc.update(sql,
                user.getUsername(),
                user.getPassword(),
                user.getFullName(),
                user.getEmail(),
                user.isEnabled());


    }

    @Override
    public void disableUser(Long id) {
        String sql = """
                UPDATE users SET enabled = 0 WHERE id = ?
                """;
        jdbc.update(sql, id);
    }

    @Override
    public void enableUser(Long id) {
        String sql = """
                UPDATE users SET enabled = 1 WHERE id = ?
                """;
        jdbc.update(sql, id);
    }

    @Override
    public void saveRole(String username, String role) {
        try {
            // 1. Find the user's ID based on their username
            Long userId = jdbc.queryForObject(
                    "SELECT id FROM users WHERE username = ?",
                    Long.class,
                    username
            );

            // 2. Find the role's ID based on the authority name (e.g., 'ROLE_USER')
            Integer roleId = jdbc.queryForObject(
                    "SELECT id FROM roles WHERE name = ?",
                    Integer.class,
                    role
            );

            if (userId == null || roleId == null) {
                // Log or handle the case where user or role wasn't found (shouldn't happen if setup is correct)
                System.err.println("Could not find user or role ID for " + username + " and role " + role);
                return;
            }

            // 3. Insert the user ID and role ID into the junction table
            String sql = "INSERT INTO users_roles (user_id, role_id) VALUES (?, ?)";
            jdbc.update(sql, userId, roleId);

        } catch (EmptyResultDataAccessException e) {
            System.err.println("Error saving authority: User or Role does not exist in the database. Details: " + e.getMessage());
        }
    }

}
