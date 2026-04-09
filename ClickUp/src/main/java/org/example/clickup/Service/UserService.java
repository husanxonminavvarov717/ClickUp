package org.example.clickup.Service;

import org.example.clickup.Dto.UserDto;
import org.example.clickup.Model.Result;
import org.example.clickup.Model.User;
import org.example.clickup.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    UserRepo userRepo;

    public Result create(UserDto userDto) {
        boolean existsed = userRepo.existByEmail(userDto.getEmail());
        if (existsed) {
            return new Result("Bunday email Mavjun emas", false);

        }
        User user = new User();
        user.setFullName(userDto.getFullName());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setInitialLetter(userDto.getInitialLetter());
        user.setCollor(userDto.getCollor());
        user.setAvatarId(userDto.getAvatarId());
        userRepo.save(user);
        return new Result("Create", true);
    }

    public List<User> byall() {
        return userRepo.findAll();
    }

    public User byid(Long id) {
        return userRepo.findById(id).get();
    }

    public Long countuser() {
        return userRepo.count();
    }

    public Result update(Long id, UserDto userDto) {
        Optional<User> optionalUser = userRepo.findById(id);
        if (optionalUser.isPresent()) {
            User user = new User();
            user.setFullName(userDto.getFullName());
            user.setEmail(userDto.getEmail());
            user.setPassword(userDto.getPassword());
            user.setInitialLetter(userDto.getInitialLetter());
            user.setCollor(userDto.getCollor());
            user.setAvatarId(userDto.getAvatarId());
            userRepo.save(user);
    return new Result("Id not found",false);
        }
        return new Result("Updated",true);
    }
    public  Result Delete (Long id){
        Optional<User> optionalUser = userRepo.findById(id);
        if (optionalUser.isPresent()) {
            User user = new User();
            userRepo.delete(user);
            return new Result("Id Not Found",false);
        }
        return new Result("deleted",true);
    }
}
