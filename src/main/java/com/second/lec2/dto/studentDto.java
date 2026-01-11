package com.second.lec2.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
//step 3 create dto 
@Data                               //hme getter and setter banane ki need nhi h
@AllArgsConstructor
@NoArgsConstructor             // constructor ki need nhi h 
public class studentDto {
    private long id;
    private String name;
    private String email;
}
