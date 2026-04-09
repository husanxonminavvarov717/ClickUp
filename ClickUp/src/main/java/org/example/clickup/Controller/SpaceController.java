package org.example.clickup.Controller;

import org.example.clickup.Dto.SpaceDto;
import org.example.clickup.Model.Result;
import org.example.clickup.Model.Space;
import org.example.clickup.Service.SpaceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/space")
public class SpaceController {

    @Autowired
    SpaceService spaceService;

    @GetMapping
    public List<Space> all() {
        return spaceService.byall();
    }

    @GetMapping("/{id}")
    public Space byid(@PathVariable Long id) {
        return spaceService.byid(id);
    }

    @PostMapping
    public Result add(@RequestBody SpaceDto spaceDto) {
        return spaceService.create(spaceDto);
    }

    @PutMapping("/{id}")
    public Result edit(@PathVariable Long id, @RequestBody SpaceDto spaceDto) {
        return spaceService.update(id,spaceDto);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        return spaceService.Delete(id);
    }
}