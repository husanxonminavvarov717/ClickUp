package org.example.clickup.Repository;

import org.example.clickup.Model.Space;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpaceRepo extends JpaRepository<Space, Long> {

    boolean existByName(String name);
    long count();
}