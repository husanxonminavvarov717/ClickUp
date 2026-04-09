package org.example.clickup.Controller;

import org.example.clickup.Dto.AttachmentDto;
import org.example.clickup.Model.Attachment;
import org.example.clickup.Model.Result;
import org.example.clickup.Service.AttachmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/attachment")
public class AttachmentController {

    @Autowired
    AttachmentService attachmentService;

    @GetMapping
    public List<Attachment> all() {
        return attachmentService.byall();
    }

    @GetMapping("/{id}")
    public Attachment byid(@PathVariable Long id) {
        return attachmentService.byid(id);
    }

    @PostMapping
    public Result add(@RequestBody AttachmentDto attachmentDto) {
        return attachmentService.create(attachmentDto);
    }

    @PutMapping("/{id}")
    public Result edit(@PathVariable Long id, @RequestBody AttachmentDto attachmentDto) {
        return attachmentService.update(id,attachmentDto);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        return attachmentService.Delete(id);
    }
}