package org.example.clickup.Repository;

import org.example.clickup.Model.ClickApps;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClickAppsRepo extends JpaRepository<ClickApps, Long> {

    boolean existByName(String name);
    long count();
}