package org.example.clickup.Repository;

import org.example.clickup.Model.Workspace;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkspaceRepo extends JpaRepository<Workspace, Long> {
}
