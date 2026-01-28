package com.taskmanager.taml.mapper;

import com.taskmanager.taml.DTO.PanelDTO;
import com.taskmanager.taml.DTO.TaskFullDataDTO;
import com.taskmanager.taml.DTO.UsersDTO;
import com.taskmanager.taml.model.Task;
import com.taskmanager.taml.model.Panel;
import com.taskmanager.taml.model.Users;

public class Mapper{

    public static TaskFullDataDTO toDto(Task task){
        return TaskFullDataDTO.builder()
        .id(task.getId())
        .title(task.getTitle())
        .content(task.getContent())
        .build();
    }

    public static Task toTask(TaskFullDataDTO taskDto){
        Task task = new Task();
        task.setId(taskDto.getId());
        task.setTitle(taskDto.getTitle());
        task.setContent(taskDto.getContent());
        return task;
    }

    public static UsersDTO toDto(Users users){
        return UsersDTO.builder()
        .id(users.getId())
        .NickName(users.getNickName())
        .Email(users.getEmail())
        .Rol(users.getRol())
        .UserPassword(users.getUserPassword())
        .build();
    }

    public static PanelDTO toDto(Panel panel){
        return PanelDTO.builder()
        .id(panel.getId())
        .PanelName(panel.getPanelName())
        .PanelDescription(panel.getPanelDescription())
        .build();
    }
}