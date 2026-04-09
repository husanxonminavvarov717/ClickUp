package org.example.clickup.Service;

import org.example.clickup.Dto.SpaceDto;
import org.example.clickup.Model.Result;
import org.example.clickup.Model.Space;
import org.example.clickup.Repository.SpaceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SpaceService {

    @Autowired
    SpaceRepo spaceRepo;

    public Result create(SpaceDto dto) {
        Space space = new Space();
        space.setName(dto.getName());
        space.setColor(dto.getColor());
        space.setWorkspaceId(dto.getWorkspaceId());
        space.setInitialLetter(dto.getInitialLetter());
        space.setIconId(dto.getIconId());
        space.setAvatarId(dto.getAvatarId());
        space.setOwnerId(dto.getOwnerId());
        space.setAccessType(dto.getAccessType());
        spaceRepo.save(space);
        return new Result("Create", true);
    }

    public List<Space> byall() {
        return spaceRepo.findAll();
    }

    public Space byid(Long id) {
        return spaceRepo.findById(id).get();
    }

    public Long countspace() {
        return spaceRepo.count();
    }

    public Result update(Long id, SpaceDto dto) {
        Optional<Space> optional = spaceRepo.findById(id);
        if (optional.isPresent()) {
            Space space = new Space();
            space.setName(dto.getName());
            space.setColor(dto.getColor());
            space.setWorkspaceId(dto.getWorkspaceId());
            space.setInitialLetter(dto.getInitialLetter());
            space.setIconId(dto.getIconId());
            space.setAvatarId(dto.getAvatarId());
            space.setOwnerId(dto.getOwnerId());
            space.setAccessType(dto.getAccessType());
            spaceRepo.save(space);
            return new Result("Id not found", false);
        }
        return new Result("Updated", true);
    }

    public Result Delete(Long id) {
        Optional<Space> optional = spaceRepo.findById(id);
        if (optional.isPresent()) {
            Space space = new Space();
            spaceRepo.delete(space);
            return new Result("Id Not Found", false);
        }
        return new Result("deleted", true);
    }
}