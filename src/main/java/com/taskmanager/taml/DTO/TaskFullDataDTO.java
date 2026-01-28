package com.taskmanager.taml.DTO;

import lombok.Builder;
import lombok.Data;
@Builder
@Data
public class TaskFullDataDTO {

    private Long id;
    private String title;
    private String content;
    
}
