package org.example.clickup.Controller;

import org.example.clickup.Dto.WorkspaceRoleDto;
import org.example.clickup.Model.Result;
import org.example.clickup.Model.WorkspaceRole;
import org.example.clickup.Service.WorkspaceRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/workspaceRole")
public class WorkspaceRoleController {

    @Autowired
    WorkspaceRoleService workspaceRoleService;

    @GetMapping
    public List<WorkspaceRole> all() {
        return workspaceRoleService.byall();
    }

    @GetMapping("/{id}")
    public WorkspaceRole byid(@PathVariable Long id) {
        return workspaceRoleService.byid(id);
    }

    @PostMapping
    public Result add(@RequestBody WorkspaceRoleDto workspaceRoleDto) {
        return workspaceRoleService.create(workspaceRoleDto);
    }

    @PutMapping("/{id}")
    public Result edit(@PathVariable Long id, @RequestBody WorkspaceRoleDto workspaceRoleDto) {
        return workspaceRoleService.update(id,workspaceRoleDto);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        return workspaceRoleService.Delete(id);
    }
}