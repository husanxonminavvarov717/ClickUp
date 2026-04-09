package org.example.clickup.Controller;

import org.example.clickup.Dto.WorkspaceDto;
import org.example.clickup.Model.Result;
import org.example.clickup.Model.User;
import org.example.clickup.Model.Workspace;
import org.example.clickup.Service.WorkspaceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class WorkspaceController {
    @Autowired
    WorkspaceService workspaceService;

    @GetMapping
    public List<Workspace> all (){
        return workspaceService.byall();
    }
    @GetMapping("/{id}")
    public Workspace byid(@PathVariable Long id){
        return workspaceService.findbyid(id);
    }
    @PostMapping
    public Result add (@RequestBody WorkspaceDto workspaceDto){
        return  workspaceService.create(workspaceDto);
    }
    @PutMapping("/{id}")
    public Result edit (@PathVariable Long id , @RequestBody WorkspaceDto workspaceDto){
        return workspaceService.update(id,workspaceDto);
    }
    @DeleteMapping("/{id}")
    public Result delete (@PathVariable Long id){
        return workspaceService.delete(id);
    }
}
