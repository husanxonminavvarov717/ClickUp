package org.example.clickup.Repository;

import org.example.clickup.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {
    boolean existByEmail(String email);
    long count ();
}
