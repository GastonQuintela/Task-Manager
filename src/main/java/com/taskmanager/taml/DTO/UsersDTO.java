package com.taskmanager.taml.DTO;

import lombok.Builder;
import lombok.Data;
@Builder
@Data
public class UsersDTO {
    
    private Long id;
    private String nickName;
    private String email;
    private Integer rol;
    private String userPassword;
}
