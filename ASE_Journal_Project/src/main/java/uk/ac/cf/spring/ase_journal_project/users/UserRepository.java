package uk.ac.cf.spring.ase_journal_project.users;

import java.util.List;

public interface UserRepository {

    void save(User user);

    void saveRole(String username, String role);

    void disableUser(Long id);

    void enableUser(Long id);

    List<User> findAllUsers();

    Long findIdByUsername(String username);
}
