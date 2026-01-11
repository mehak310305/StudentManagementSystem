package com.second.lec2.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.second.lec2.entity.student;
// here we write all queries

public interface studentRepository  extends JpaRepository<student, Long>{
    
}
