package org.example.clickup.Controller;

import org.example.clickup.Dto.WorkspaceUserDto;
import org.example.clickup.Model.Result;
import org.example.clickup.Model.WorkspaceUser;
import org.example.clickup.Service.WorkspaceUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/workspaceUser")
public class WorkspaceUserController {

    @Autowired
    WorkspaceUserService workspaceUserService;

    @GetMapping
    public List<WorkspaceUser> all() {
        return workspaceUserService .byall();
    }

    @GetMapping("/{id}")
    public WorkspaceUser byid(@PathVariable Long id) {
        return workspaceUserService.byid(id);
    }

    @PostMapping
    public Result add(@RequestBody WorkspaceUserDto workspaceUserDto) {
        return workspaceUserService.create(workspaceUserDto);
    }

    @PutMapping("/{id}")
    public Result edit(@PathVariable Long id, @RequestBody WorkspaceUserDto workspaceUserDto) {
        return workspaceUserService.update(id, workspaceUserDto);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        return workspaceUserService.Delete(id);
    }
}