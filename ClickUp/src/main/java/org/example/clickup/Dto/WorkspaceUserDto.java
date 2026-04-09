package org.example.clickup.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkspaceUserDto {

    private Long workspaceId;
    private Long userId;
    private Long workspaceRoleId;
    private LocalDateTime dateInvited;
    private LocalDateTime dateJoined;
}