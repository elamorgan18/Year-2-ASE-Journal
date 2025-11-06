package uk.ac.cf.spring.ase_journal_project.users;

import java.util.List;

public interface UserRepository {

    void save(User user);

    void saveRole(String username, String role);

    void disableUser(String username);

    void enableUser(String username);

    List<User> findAllUsers();
}
