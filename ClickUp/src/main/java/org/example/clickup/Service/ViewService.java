package org.example.clickup.Service;

import org.example.clickup.Dto.ViewDto;
import org.example.clickup.Model.Result;
import org.example.clickup.Model.View;
import org.example.clickup.Repository.ViewRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ViewService {

    @Autowired
    ViewRepo viewRepo;

    public Result create(ViewDto dto) {
        View view = new View();
        view.setName(dto.getName());
        view.setIconId(dto.getIconId());
        viewRepo.save(view);
        return new Result("Create", true);
    }

    public List<View> byall() {
        return viewRepo.findAll();
    }

    public View byid(Long id) {
        return viewRepo.findById(id).get();
    }

    public Long countview() {
        return viewRepo.count();
    }

    public Result update(Long id, ViewDto dto) {
        Optional<View> optional = viewRepo.findById(id);
        if (optional.isPresent()) {
            View view = new View();
            view.setName(dto.getName());
            view.setIconId(dto.getIconId());
            viewRepo.save(view);
            return new Result("Id not found", false);
        }
        return new Result("Updated", true);
    }

    public Result Delete(Long id) {
        Optional<View> optional = viewRepo.findById(id);
        if (optional.isPresent()) {
            View view = new View();
            viewRepo.delete(view);
            return new Result("Id Not Found", false);
        }
        return new Result("deleted", true);
    }
}