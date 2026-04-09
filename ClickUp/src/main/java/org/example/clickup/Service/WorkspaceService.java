package org.example.clickup.Service;

import org.example.clickup.Dto.WorkspaceDto;
import org.example.clickup.Model.Result;
import org.example.clickup.Model.Workspace;
import org.example.clickup.Repository.WorkspaceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WorkspaceService {
    @Autowired
    WorkspaceRepo workspaceRepo;

    public Result create(WorkspaceDto workspaceDto) {
        Workspace workspace = new Workspace();
        workspace.setName(workspaceDto.getName());
        workspace.setCollor(workspaceDto.getCollor());
        workspace.setOwnerId(workspaceDto.getOwnerId());
        workspace.setInitialLetter(workspaceDto.getInitialLetter());
        workspace.setAwatarId(workspaceDto.getAwatarId());
        workspaceRepo.save(workspace);
        return new Result("Created", true);
    }

    public List<Workspace> byall() {
        return workspaceRepo.findAll();
    }

    public Workspace findbyid(Long id) {
        return workspaceRepo.findById(id).get();
    }

    public Result update(Long id, WorkspaceDto workspaceDto) {
        Optional<Workspace> optionalWorkspace = workspaceRepo.findById(id);
        if (optionalWorkspace.isPresent()) {
            Workspace workspace = new Workspace();
            workspace.setName(workspaceDto.getName());
            workspace.setCollor(workspaceDto.getCollor());
            workspace.setOwnerId(workspaceDto.getOwnerId());
            workspace.setInitialLetter(workspaceDto.getInitialLetter());
            workspace.setAwatarId(workspaceDto.getAwatarId());
            workspaceRepo.save(workspace);
            return new Result("Id not found",false);
        }
        return new Result("Updated",true);
    }
    public Result delete (Long id){
        Optional<Workspace> optionalWorkspace = workspaceRepo.findById(id);
        if (optionalWorkspace.isPresent()) {
            Workspace workspace = new Workspace();
            workspaceRepo.delete(workspace);
            return new Result("Id not found",false);
        }
        return new Result("Deleted",true);
    }

}
