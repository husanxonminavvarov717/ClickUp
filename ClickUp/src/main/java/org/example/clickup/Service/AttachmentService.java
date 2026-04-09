package org.example.clickup.Service;

import org.example.clickup.Dto.AttachmentDto;
import org.example.clickup.Model.Attachment;
import org.example.clickup.Model.Result;
import org.example.clickup.Repository.AttachmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AttachmentService {

    @Autowired
    AttachmentRepo attachmentRepo;

    public Result create(AttachmentDto dto) {
        Attachment attachment = new Attachment();
        attachment.setName(dto.getName());
        attachment.setOriginalName(dto.getOriginalName());
        attachmentRepo.save(attachment);
        return new Result("Create", true);
    }

    public List<Attachment> byall() {
        return attachmentRepo.findAll();
    }

    public Attachment byid(Long id) {
        return attachmentRepo.findById(id).get();
    }

    public Long countattachment() {
        return attachmentRepo.count();
    }

    public Result update(Long id, AttachmentDto dto) {
        Optional<Attachment> optional = attachmentRepo.findById(id);
        if (optional.isPresent()) {
            Attachment attachment = new Attachment();
            attachment.setName(dto.getName());
            attachment.setOriginalName(dto.getOriginalName());
            attachmentRepo.save(attachment);
            return new Result("Id not found", false);
        }
        return new Result("Updated", true);
    }

    public Result Delete(Long id) {
        Optional<Attachment> optional = attachmentRepo.findById(id);
        if (optional.isPresent()) {
            Attachment attachment = new Attachment();
            attachmentRepo.delete(attachment);
            return new Result("Id Not Found", false);
        }
        return new Result("deleted", true);
    }
}