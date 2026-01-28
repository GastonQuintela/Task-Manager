package com.taskmanager.taml.service;

import java.util.List;

import com.taskmanager.taml.repository.UsersRespository;
import com.taskmanager.taml.mapper.Mapper;

import com.taskmanager.taml.DTO.UsersDTO;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class UsersService implements IUsersService {
    
    @Autowired
    private UsersRespository repo;

    @Override
    public List<UsersDTO> getAllUsers() {
        return repo.findAll().stream().map(Mapper::toDto).toList();
    }

    @Override
    public UsersDTO createUser(UsersDTO usersDTO){
        // return repo.save(null);
        return null;
    };

    @Override
    public UsersDTO getUserById(Long id){
        return repo.findById(id).map(Mapper::toDto).orElse(null);
    };

    @Override
    public UsersDTO updateUser(Long id, UsersDTO usersDTO){
        return repo.count()> 0 ? usersDTO : null;
    };

    @Override
    public void deleteUser(Long id){
        repo.deleteById(id);
    };
    
}
