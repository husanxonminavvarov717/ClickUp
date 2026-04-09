package org.example.clickup.Service;

import org.example.clickup.Dto.SpaceUserDto;
import org.example.clickup.Model.Result;
import org.example.clickup.Model.SpaceUser;
import org.example.clickup.Repository.SpaceUserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SpaceUserService {
    @Autowired
    SpaceUserRepo spaceUserRepo;

    public Result create(SpaceUserDto spaceUserDto) {
        SpaceUser spaceUser = new SpaceUser();
        spaceUser.setSpaceId(spaceUserDto.getSpaceId());
        spaceUser.setMemberId(spaceUserDto.getMemberId());
        spaceUserRepo.save(spaceUser);
        return new Result("Save", true);
    }

    public List<SpaceUser> byall() {
        return spaceUserRepo.findAll();
    }

    public SpaceUser byId(Long id) {
        return spaceUserRepo.findById(id).get();
    }

    public Result update(Long id, SpaceUserDto spaceUserDto) {
        Optional<SpaceUser> optionalSpaceUser = spaceUserRepo.findById(id);
        if (optionalSpaceUser.isPresent()) {
            SpaceUser spaceUser = new SpaceUser();
            spaceUser.setSpaceId(spaceUserDto.getSpaceId());
            spaceUser.setMemberId(spaceUserDto.getMemberId());
            spaceUserRepo.save(spaceUser);
            return new Result("Id not found", false);
        }
        return new Result("Updated", true);
    }

    public Result Delete(Long id) {
        Optional<SpaceUser> optionalSpaceUser = spaceUserRepo.findById(id);
        if (optionalSpaceUser.isPresent()) {
            SpaceUser spaceUser = new SpaceUser();
            spaceUserRepo.delete(spaceUser);
            return new Result("Id not found",false);
        }
        return new Result("Deleted",true);
    }
}
