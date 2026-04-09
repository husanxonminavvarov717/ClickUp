package org.example.clickup.Repository;

import org.example.clickup.Model.WorkspacePermission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkspacePermissionRepo extends JpaRepository<WorkspacePermission,Long> {
    boolean existByEmail(String Email);
    long count();
}
