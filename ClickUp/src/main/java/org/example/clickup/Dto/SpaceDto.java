package org.example.clickup.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SpaceDto {

    private String name;
    private String color;
    private Long workspaceId;
    private String initialLetter;
    private Long iconId;
    private Long avatarId;
    private Long ownerId;
    private String accessType;
}