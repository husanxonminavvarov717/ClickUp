package org.example.clickup.Service;

import org.example.clickup.Dto.WorkspaceUserDto;
import org.example.clickup.Model.Result;
import org.example.clickup.Model.WorkspaceUser;
import org.example.clickup.Repository.WorkspaceUserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WorkspaceUserService {

    @Autowired
    WorkspaceUserRepo workspaceUserRepo;

    public Result create(WorkspaceUserDto dto) {
        WorkspaceUser user = new WorkspaceUser();
        user.setWorkspaceId(dto.getWorkspaceId());
        user.setUserId(dto.getUserId());
        user.setWorkspaceRoleId(dto.getWorkspaceRoleId());
        user.setDateInvited(dto.getDateInvited());
        user.setDateJoined(dto.getDateJoined());
        workspaceUserRepo.save(user);
        return new Result("Create", true);
    }

    public List<WorkspaceUser> byall() {
        return workspaceUserRepo.findAll();
    }

    public WorkspaceUser byid(Long id) {
        return workspaceUserRepo.findById(id).get();
    }

    public Long countworkspaceUser() {
        return workspaceUserRepo.count();
    }

    public Result update(Long id, WorkspaceUserDto dto) {
        Optional<WorkspaceUser> optional = workspaceUserRepo.findById(id);
        if (optional.isPresent()) {
            WorkspaceUser user = new WorkspaceUser();
            user.setWorkspaceId(dto.getWorkspaceId());
            user.setUserId(dto.getUserId());
            user.setWorkspaceRoleId(dto.getWorkspaceRoleId());
            user.setDateInvited(dto.getDateInvited());
            user.setDateJoined(dto.getDateJoined());
            workspaceUserRepo.save(user);
            return new Result("Id not found", false);
        }
        return new Result("Updated", true);
    }

    public Result Delete(Long id) {
        Optional<WorkspaceUser> optional = workspaceUserRepo.findById(id);
        if (optional.isPresent()) {
            WorkspaceUser user = new WorkspaceUser();
            workspaceUserRepo.delete(user);
            return new Result("Id Not Found", false);
        }
        return new Result("deleted", true);
    }
}