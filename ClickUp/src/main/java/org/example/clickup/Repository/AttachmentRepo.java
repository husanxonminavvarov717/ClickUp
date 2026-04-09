package org.example.clickup.Repository;

import org.example.clickup.Model.Attachment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttachmentRepo extends JpaRepository<Attachment, Long> {

    boolean existByName(String name);
    long count();
}