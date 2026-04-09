package org.example.clickup.Repository;

import org.example.clickup.Model.Icon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IconRepo extends JpaRepository<Icon, Long> {

    boolean existByAttachmentId(Long attachmentId);
    long count();
}