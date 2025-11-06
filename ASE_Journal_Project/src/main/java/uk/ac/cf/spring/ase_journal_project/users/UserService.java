package uk.ac.cf.spring.ase_journal_project.users;

import java.util.List;

public interface UserService {

    void addUser(User user);

    void disableUser(String user);

    List<User> listAllUsers();

    void enableUser(String user);
}
