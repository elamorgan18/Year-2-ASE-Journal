package uk.ac.cf.spring.ase_journal_project.users;

import java.util.List;

public interface UserService {

    void addUser(User user);

    Long getCurrentUserId();

    void disableUser(Long id);

    List<User> listAllUsers();

    void enableUser(Long id);
}
