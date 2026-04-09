package org.example.clickup.Controller;

import org.example.clickup.Dto.IconDto;
import org.example.clickup.Model.Icon;
import org.example.clickup.Model.Result;
import org.example.clickup.Service.IconService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/icon")
public class IconController {

    @Autowired
    IconService iconService;

    @GetMapping
    public List<Icon> all() {
        return iconService.byall();
    }

    @GetMapping("/{id}")
    public Icon byid(@PathVariable Long id) {
        return iconService.byid(id);
    }

    @PostMapping
    public Result add(@RequestBody IconDto iconDto) {
        return iconService.create(iconDto);
    }

    @PutMapping("/{id}")
    public Result edit(@PathVariable Long id, @RequestBody IconDto iconDto) {
        return iconService.update(id,iconDto);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        return iconService.Delete(id);
    }
}