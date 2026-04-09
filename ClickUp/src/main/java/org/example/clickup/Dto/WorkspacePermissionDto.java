package org.example.clickup.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkspacePermissionDto {
    private Long workspaceRoleId;
    private String permissionENUM;
}
