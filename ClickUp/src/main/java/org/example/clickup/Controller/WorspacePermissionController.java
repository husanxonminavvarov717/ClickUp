package org.example.clickup.Controller;

import org.example.clickup.Dto.WorkspacePermissionDto;
import org.example.clickup.Model.Result;
import org.example.clickup.Model.WorkspacePermission;
import org.example.clickup.Service.WorkspacePermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class WorspacePermissionController {
    @Autowired
    WorkspacePermissionService workspacePermissionService;

    @GetMapping
    public List<WorkspacePermission> byall(){
        return workspacePermissionService.byall();
    }
    @GetMapping("/{id}")
    public WorkspacePermission findById(@PathVariable Long id){
        return workspacePermissionService.findbyid(id);
    }
    @PostMapping
    public Result add(@RequestBody WorkspacePermissionDto workspacePermissionDto){
        return workspacePermissionService.create(workspacePermissionDto);
    }
    @PutMapping("/{id}")
    public Result edit(@RequestBody WorkspacePermissionDto workspacePermissionDto,@PathVariable Long id){
        return workspacePermissionService.update(id,workspacePermissionDto);
    }
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id){
        return  workspacePermissionService.delete(id);
    }

}
