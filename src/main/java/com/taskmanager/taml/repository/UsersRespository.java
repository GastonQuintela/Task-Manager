package com.taskmanager.taml.repository;

import com.taskmanager.taml.model.Users;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersRespository extends JpaRepository<Users, Long> {

}
