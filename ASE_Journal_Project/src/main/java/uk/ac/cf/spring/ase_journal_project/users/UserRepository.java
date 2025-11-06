package uk.ac.cf.spring.ase_journal_project.users;

public interface UserRepository {

    void save(User user);

    void saveRole(String username, String role);

    void disableUser(String username);
}
