package com.taskmanager.taml.service;

import java.util.List;

import com.taskmanager.taml.DTO.UsersDTO;

public interface IUsersService {

    List<UsersDTO> getAllUsers();
    UsersDTO createUser(UsersDTO usersDTO);
    UsersDTO getUserById(Long id);
    UsersDTO updateUser(Long id, UsersDTO usersDTO);
    void deleteUser(Long id);
    
}
