package org.example.clickup.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkspaceDto {
    private String name;
    private String collor;
    private Long ownerId;
    private String initialLetter;
    private Long awatarId;
}
