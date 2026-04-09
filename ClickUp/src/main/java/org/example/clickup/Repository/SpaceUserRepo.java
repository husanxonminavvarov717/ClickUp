package org.example.clickup.Repository;

import org.example.clickup.Model.SpaceUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpaceUserRepo extends JpaRepository<SpaceUser,Long> {
}
