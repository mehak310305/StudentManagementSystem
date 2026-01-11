package com.second.lec2.service.impl;
import java.util.List;
import java.util.Map;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.second.lec2.dto.studentDto;
import com.second.lec2.entity.student;
import com.second.lec2.dto.addstudentRequestDto;
import com.second.lec2.repository.studentRepository;
import com.second.lec2.service.studentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor  //make constructor of all finals 
public class studentServiceImplementation implements studentService {
    private final studentRepository studentRepository; 
     //private final + constructor=@autowired likjne ki jarurat nhi h 
    private final ModelMapper modelMapper;
     @Override
   public List<studentDto> getAllStudents() {
    // repository se data lena  means db se pura data le liye and  return list <student> entity 
    List<student> students=studentRepository.findAll();
    //but controller ko entity nhi de skate not good practice so we convert entity to dto 
     List<studentDto> studentDtoList= students.stream().map( student->modelMapper.map(student,studentDto.class))
    . toList();
     return studentDtoList;
}
@Override
public  studentDto getStudentById(Long id){
  student student= studentRepository.findById(id)
  .orElseThrow(()->new IllegalArgumentException("student not found "+ id));
 return  modelMapper.map(student,studentDto.class);
}

@Override
  public studentDto createnewStudent(addstudentRequestDto addstudentRequestDto) {
  student newstudent=modelMapper.map(addstudentRequestDto,student.class);
        student Student = studentRepository.save(newstudent);
        return modelMapper.map(Student,studentDto.class);

     }
    
     @Override
     public void deleteStudentById(long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student not found in database"+id);
          }
          studentRepository.deleteById(id);
        }
    // put 
     @Override
     public studentDto updateStudent(Long id,addstudentRequestDto addStudentRequestDto) {
      //findd that student is present or not 
     student student=studentRepository.findById(id)
        .orElseThrow(()-> new IllegalArgumentException("student not found"+ id)
      );
      modelMapper.map(addStudentRequestDto,student);
      student=studentRepository.save(student);
     return  modelMapper.map(student,studentDto.class);
       }

       // patch 
     @Override
     public studentDto updatePartialStudent(Long id, Map<String, Object> updates) {
         student student=studentRepository.findById(id)
        .orElseThrow(()-> new IllegalArgumentException("student not found"+ id)
      );
      // ifit is then update 
      updates.forEach((field, value) -> {
        switch (field) {
          case "name": student.setName((String) value);
             break;
        case "email": student.setEmail((String) value);
             break;
          default:
           throw new IllegalArgumentException("FIELD IS NOT SUPPORTED ");
        }
          });
       student savedStudent=studentRepository.save(student);
        return  modelMapper.map(savedStudent,studentDto.class);
    
     }
   
    }