package com.second.lec2.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


@Data
 @AllArgsConstructor
 @NoArgsConstructor
public class addstudentRequestDto {
    @NotBlank(message="name is required")
    @Size(min=3,max=20 ,message="name should be of length 3 to 30 character")
    private String name;
    @Email    // for validation 
    @NotBlank(message="email is required")
    
    private String email;



 

    
}
