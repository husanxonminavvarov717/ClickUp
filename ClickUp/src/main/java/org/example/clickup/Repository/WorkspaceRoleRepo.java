package org.example.clickup.Repository;

import org.example.clickup.Model.WorkspaceRole;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkspaceRoleRepo extends JpaRepository<WorkspaceRole, Long> {

    boolean existByName(String name);
    long count();
}