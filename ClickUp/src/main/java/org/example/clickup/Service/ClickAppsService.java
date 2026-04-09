package org.example.clickup.Service;

import org.example.clickup.Dto.ClickAppsDto;
import org.example.clickup.Model.ClickApps;
import org.example.clickup.Model.Result;
import org.example.clickup.Repository.ClickAppsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClickAppsService {

    @Autowired
    ClickAppsRepo clickAppsRepo;

    public Result create(ClickAppsDto dto) {
        ClickApps app = new ClickApps();
        app.setName(dto.getName());
        app.setIconId(dto.getIconId());
        clickAppsRepo.save(app);
        return new Result("Create", true);
    }

    public List<ClickApps> byall() {
        return clickAppsRepo.findAll();
    }

    public ClickApps byid(Long id) {
        return clickAppsRepo.findById(id).get();
    }

    public Long countclickApps() {
        return clickAppsRepo.count();
    }

    public Result update(Long id, ClickAppsDto dto) {
        Optional<ClickApps> optional = clickAppsRepo.findById(id);
        if (optional.isPresent()) {
            ClickApps app = new ClickApps();
            app.setName(dto.getName());
            app.setIconId(dto.getIconId());
            clickAppsRepo.save(app);
            return new Result("Id not found", false);
        }
        return new Result("Updated", true);
    }

    public Result Delete(Long id) {
        Optional<ClickApps> optional = clickAppsRepo.findById(id);
        if (optional.isPresent()) {
            ClickApps app = new ClickApps();
            clickAppsRepo.delete(app);
            return new Result("Id Not Found", false);
        }
        return new Result("deleted", true);
    }
}