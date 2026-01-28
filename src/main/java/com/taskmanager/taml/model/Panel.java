package com.taskmanager.taml.model;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Data;

@Data
@Entity
@Table(name = "panels")
public class Panel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String PanelName;
    private String PanelDescription;
    // private Long UserId;

    @ManyToOne
    private Users UserId;

    @OneToMany(mappedBy = "panelId")
    private List<Task> tasks = new ArrayList<>();
}
