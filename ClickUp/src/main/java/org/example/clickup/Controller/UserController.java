package org.example.clickup.Controller;

import org.example.clickup.Dto.UserDto;
import org.example.clickup.Model.Result;
import org.example.clickup.Model.User;
import org.example.clickup.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class UserController {
    @Autowired
    UserService userService;

    @GetMapping
    public List<User> all() {
        return userService.byall();
    }

    @GetMapping("/{id}")
    public User byid(@PathVariable Long id) {
        return userService.byid(id);
    }

    @PostMapping
    public Result add (@RequestBody UserDto userDto){
        return  userService.create(userDto);
    }
    @PutMapping("/{id}")
    public Result edit (@PathVariable Long id, @RequestBody UserDto userDto){
        return userService.update(id,userDto);
    }
    @DeleteMapping("/{id}")
    public Result delete (@PathVariable Long id){
        return userService.Delete(id);
    }
}
