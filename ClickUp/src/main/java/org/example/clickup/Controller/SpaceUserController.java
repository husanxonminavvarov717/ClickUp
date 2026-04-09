package org.example.clickup.Controller;

import org.example.clickup.Dto.SpaceUserDto;
import org.example.clickup.Model.Result;
import org.example.clickup.Model.SpaceUser;
import org.example.clickup.Service.SpaceUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class SpaceUserController {
    @Autowired
    SpaceUserService spaceUserService;

    @GetMapping
    public List<SpaceUser> byall() {
        return spaceUserService.byall();
    }

    @GetMapping("/{id}")
    public SpaceUser findById(@PathVariable Long id) {
        return spaceUserService.byId(id);
    }

    @PostMapping
    public Result add(@RequestBody SpaceUserDto spaceUserDto) {
        return spaceUserService.create(spaceUserDto);
    }

    @PutMapping("/{id}")
    public Result edit(@PathVariable Long id, @RequestBody SpaceUserDto spaceUserDto) {
        return spaceUserService.update(id, spaceUserDto);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        return spaceUserService.Delete(id);
    }
}
