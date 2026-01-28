package com.taskmanager.taml.DTO;

import lombok.Builder;
import lombok.Data;
@Builder
@Data
public class UsersDTO {
    
    private Long id;
    private String NickName;
    private String Email;
    private Integer Rol;
    private String UserPassword;
}
