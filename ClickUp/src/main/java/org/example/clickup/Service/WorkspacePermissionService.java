package org.example.clickup.Service;

import org.example.clickup.Dto.WorkspaceDto;
import org.example.clickup.Dto.WorkspacePermissionDto;
import org.example.clickup.Model.Result;
import org.example.clickup.Model.WorkspacePermission;
import org.example.clickup.Repository.WorkspacePermissionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WorkspacePermissionService {
    @Autowired
    WorkspacePermissionRepo workspacePermissionRepo;

    public Result create(WorkspacePermissionDto workspacePermissionDto) {
        WorkspacePermission workspacePermission = new WorkspacePermission();
        workspacePermission.setWorkspaceRoleId(workspacePermissionDto.getWorkspaceRoleId());
        workspacePermission.setPermissionENUM(workspacePermission.getPermissionENUM());
        workspacePermissionRepo.save(workspacePermission);
        return new Result("Saqlandi", true);
    }

    public List<WorkspacePermission> byall() {
        return workspacePermissionRepo.findAll();
    }

    public WorkspacePermission findbyid(Long id) {
        return workspacePermissionRepo.findById(id).get();
    }

    public Result update(Long id, WorkspacePermissionDto workspacePermissionDto) {
        Optional<WorkspacePermission> optionalWorkspacePermission = workspacePermissionRepo.findById(id);
        if (optionalWorkspacePermission.isPresent()) {
            WorkspacePermission workspacePermission = new WorkspacePermission();
            workspacePermission.setWorkspaceRoleId(workspacePermissionDto.getWorkspaceRoleId());
            workspacePermission.setPermissionENUM(workspacePermission.getPermissionENUM());
            workspacePermissionRepo.save(workspacePermission);
            return new Result("Id not found", false);
        }
        return new Result("Updated", true);
    }

    public Result delete(Long id) {
        Optional<WorkspacePermission> optionalWorkspacePermission = workspacePermissionRepo.findById(id);
        if (optionalWorkspacePermission.isPresent()) {
            WorkspacePermission workspacePermission = new WorkspacePermission();
            workspacePermissionRepo.delete(workspacePermission);
            return new Result("Id not found", true);
        }
        return new Result("Deleted",true);
    }
}