package com.second.lec2.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class student {
    @Id   
    @GeneratedValue(strategy = GenerationType.IDENTITY) //IT MEANS ID GNEATED AUTOMATICALLY 
    private long id;
    private String name;
    private String email;
}
