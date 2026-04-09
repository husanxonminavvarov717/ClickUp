package org.example.clickup.Service;

import org.example.clickup.Dto.WorkspaceRoleDto;
import org.example.clickup.Model.Result;
import org.example.clickup.Model.WorkspaceRole;
import org.example.clickup.Repository.WorkspaceRoleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WorkspaceRoleService {

    @Autowired
    WorkspaceRoleRepo workspaceRoleRepo;

    public Result create(WorkspaceRoleDto workspaceRoleDto) {

        WorkspaceRole workspaceRole = new WorkspaceRole();
        workspaceRole.setWorkspaceId(workspaceRoleDto.getWorkspaceId());
        workspaceRole.setName(workspaceRoleDto.getName());
        workspaceRole.setExtendsRole(workspaceRoleDto.getExtendsRole());
        workspaceRoleRepo.save(workspaceRole);
        return new Result("Create", true);
    }

    public List<WorkspaceRole> byall() {
        return workspaceRoleRepo.findAll();
    }

    public WorkspaceRole byid(Long id) {
        return workspaceRoleRepo.findById(id).get();
    }

    public Long countworkspaceRole() {
        return workspaceRoleRepo.count();
    }

    public Result update(Long id, WorkspaceRoleDto workspaceRoleDto) {
        Optional<WorkspaceRole> optional = workspaceRoleRepo.findById(id);
        if (optional.isPresent()) {
            WorkspaceRole workspaceRole = new WorkspaceRole();
            workspaceRole.setWorkspaceId(workspaceRoleDto.getWorkspaceId());
            workspaceRole.setName(workspaceRoleDto.getName());
            workspaceRole.setExtendsRole(workspaceRoleDto.getExtendsRole());
            workspaceRoleRepo.save(workspaceRole);
            return new Result("Id not found", false);
        }
        return new Result("Updated", true);
    }

    public Result Delete(Long id) {
        Optional<WorkspaceRole> optional = workspaceRoleRepo.findById(id);
        if (optional.isPresent()) {
            WorkspaceRole workspaceRole = new WorkspaceRole();
            workspaceRoleRepo.delete(workspaceRole);
            return new Result("Id Not Found", false);
        }
        return new Result("deleted", true);
    }
}