package org.example.clickup.Service;

import org.example.clickup.Dto.IconDto;
import org.example.clickup.Model.Icon;
import org.example.clickup.Model.Result;
import org.example.clickup.Repository.IconRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class IconService {

    @Autowired
    IconRepo iconRepo;

    public Result create(IconDto dto) {
        Icon icon = new Icon();
        icon.setAttachmentId(dto.getAttachmentId());
        icon.setColor(dto.getColor());
        iconRepo.save(icon);
        return new Result("Create", true);
    }

    public List<Icon> byall() {
        return iconRepo.findAll();
    }

    public Icon byid(Long id) {
        return iconRepo.findById(id).get();
    }

    public Long counticon() {
        return iconRepo.count();
    }

    public Result update(Long id, IconDto dto) {
        Optional<Icon> optional = iconRepo.findById(id);
        if (optional.isPresent()) {
            Icon icon = new Icon();
            icon.setAttachmentId(dto.getAttachmentId());
            icon.setColor(dto.getColor());
            iconRepo.save(icon);
            return new Result("Id not found", false);
        }
        return new Result("Updated", true);
    }

    public Result Delete(Long id) {
        Optional<Icon> optional = iconRepo.findById(id);
        if (optional.isPresent()) {
            Icon icon = new Icon();
            iconRepo.delete(icon);
            return new Result("Id Not Found", false);
        }
        return new Result("deleted", true);
    }
}