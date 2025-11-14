package uk.ac.cf.spring.ase_journal_project.users;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    @Query("SELECT DISTINCT u FROM User u JOIN u.roles r WHERE r.name <> 'ROLE_ADMIN' ORDER BY u.id ASC")
    List<User> findAllNonAdminUsers(); // replaces findAllUsers()

//    @Modifying
//    @Transactional
//    @Query("UPDATE User u SET u.enabled = false WHERE u.id = :id")
//    void disableUser(Long id);
//
//    @Modifying
//    @Transactional
//    @Query("UPDATE User u SET u.enabled = true WHERE u.id = :id")
//    void enableUser(Long id);
}
