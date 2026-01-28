package com.taskmanager.taml.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/panelView")
public class panelView {
    
    @GetMapping
    public String panelView() {
        return "panelView";
    }
}
