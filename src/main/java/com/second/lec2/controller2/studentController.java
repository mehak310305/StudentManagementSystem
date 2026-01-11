package com.second.lec2.controller2;
import java.util.List;
import java.util.Map;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


import com.second.lec2.dto.addstudentRequestDto;
// import com.second.lec2.dto.addstudentDto;
import com.second.lec2.dto.studentDto;
import com.second.lec2.service.studentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")     //it mean post get delete main path m /students likhne ki need nhi h 
public class studentController{
    private final studentService studentService;

    @GetMapping
    public List<studentDto> getStudent(){
        return studentService.getAllStudents();
    } 
   
      @GetMapping("/{id}")
     public studentDto getStudentbyid(@PathVariable long id){
         return studentService.getStudentById(id);

     } 
     // @request body tke json data from client request and convert it into te java object and pass that object to the controoller method
     //response entity api response data along with http status code and optional header
    @PostMapping
    public ResponseEntity<studentDto> createnewStudent (@RequestBody @Valid addstudentRequestDto addstudentRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createnewStudent (addstudentRequestDto));
        
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAStudent(@PathVariable Long id){
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build(); // here no content means the requestwas successful but nothing to return in body 
    }

    @PutMapping("/{id}")
    public ResponseEntity<studentDto> updateStudent(@PathVariable Long id, @RequestBody addstudentRequestDto addstudentRequestDto){
        return ResponseEntity.ok(studentService.updateStudent(id, addstudentRequestDto));
    }
    // patch mapping 
   @PatchMapping("/{id}")
    public ResponseEntity<studentDto> updatePartialStudent(@PathVariable Long id, @RequestBody
        Map<String,Object> updates ) // string is key (field ka name) and objectis value mean field m kya change karna h 
        {
            return ResponseEntity.ok(studentService.updatePartialStudent(id,updates));
    }




    
}
     

    

