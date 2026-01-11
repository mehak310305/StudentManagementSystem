package com.second.lec2.service;
import java .util.List;
import java.util.Map;
import com.second.lec2.dto.addstudentRequestDto;
import com.second.lec2.dto.studentDto;
public  interface studentService {

    List<studentDto> getAllStudents();
    studentDto getStudentById(Long id);
     // for post
    studentDto createnewStudent(addstudentRequestDto addstudentRequestDto);
    //for delete mapping 
 
	void deleteStudentById(long id);
  
// put mapping
    studentDto updateStudent(Long id, addstudentRequestDto addstudentRequestDto);
    // patch mapping
    studentDto updatePartialStudent(Long id, Map<String,Object> updates);
    // studentdto is return 
}
