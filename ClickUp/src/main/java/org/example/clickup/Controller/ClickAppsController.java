package org.example.clickup.Controller;

import org.example.clickup.Dto.ClickAppsDto;
import org.example.clickup.Model.ClickApps;
import org.example.clickup.Model.Result;
import org.example.clickup.Service.ClickAppsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clickApps")
public class ClickAppsController {

    @Autowired
    ClickAppsService clickAppsService;

    @GetMapping
    public List<ClickApps> all() {
        return clickAppsService.byall();
    }

    @GetMapping("/{id}")
    public ClickApps byid(@PathVariable Long id) {
        return clickAppsService.byid(id);
    }

    @PostMapping
    public Result add(@RequestBody ClickAppsDto clickAppsDto) {
        return clickAppsService.create(clickAppsDto);
    }

    @PutMapping("/{id}")
    public Result edit(@PathVariable Long id, @RequestBody ClickAppsDto clickAppsDto) {
        return clickAppsService.update(id,clickAppsDto);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        return clickAppsService.Delete(id);
    }
}