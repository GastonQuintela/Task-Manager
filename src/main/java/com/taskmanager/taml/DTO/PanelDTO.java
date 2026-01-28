package com.taskmanager.taml.DTO;

import lombok.Builder;
import lombok.Data;
@Builder
@Data
public class PanelDTO {

    private Long id;
    private String PanelName;
    private String PanelDescription;

}
