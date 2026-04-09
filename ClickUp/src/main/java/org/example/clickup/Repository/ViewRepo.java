package org.example.clickup.Repository;

import org.example.clickup.Model.View;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ViewRepo extends JpaRepository<View, Long> {

    boolean existByName(String name);
    long count();
}