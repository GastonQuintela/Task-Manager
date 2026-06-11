package com.taskmanager.taml.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

import com.taskmanager.taml.DTO.UsersDTO;
import com.taskmanager.taml.service.UsersService;

@RestController
@RequestMapping("/panelView")
public class panelView {
    private final UsersService service;

    @Autowired
    public panelView(UsersService service) {
        this.service = service;
    }


    @GetMapping
    public ResponseEntity<?> panelView() {
        try {
            ResponseEntity<List<UsersDTO>> response = ResponseEntity.ok().body(service.getAllUsers());
            return response;
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.getMessage() + " Error in panelView controller");
        }
    }
}
