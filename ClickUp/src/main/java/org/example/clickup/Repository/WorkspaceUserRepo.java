package org.example.clickup.Repository;

import org.example.clickup.Model.WorkspaceUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkspaceUserRepo extends JpaRepository<WorkspaceUser, Long> {

    boolean existByUserId(Long userId);
    long count();
}