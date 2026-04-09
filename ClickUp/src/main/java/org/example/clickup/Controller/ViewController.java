package org.example.clickup.Controller;

import org.example.clickup.Dto.ViewDto;
import org.example.clickup.Model.Result;
import org.example.clickup.Model.View;
import org.example.clickup.Service.ViewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/view")
public class ViewController {

    @Autowired
    ViewService viewService;

    @GetMapping
    public List<View> all() {
        return viewService.byall();
    }

    @GetMapping("/{id}")
    public View byid(@PathVariable Long id) {
        return viewService.byid(id);
    }

    @PostMapping
    public Result add(@RequestBody ViewDto viewDto) {
        return viewService.create(viewDto);
    }

    @PutMapping("/{id}")
    public Result edit(@PathVariable Long id, @RequestBody ViewDto viewDto) {
        return viewService.update(id,viewDto);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        return viewService.Delete(id);
    }
}