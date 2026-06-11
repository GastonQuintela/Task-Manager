package com.taskmanager.taml.DTO;

import lombok.Builder;
import lombok.Data;
@Builder
@Data
public class PanelDTO {

    private Long id;
    private String panelName;
    private String panelDescription;

}
