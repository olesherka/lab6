package com.example.javaeelab5.mapper;
import com.example.javaeelab5.dto.student.*; import com.example.javaeelab5.entity.Student;
import org.springframework.stereotype.Component;
@Component
public class StudentMapper {
    public Student toEntity(StudentCreateDto dto){ Student s=new Student(); s.setFirstName(dto.getFirstName().trim()); s.setLastName(dto.getLastName().trim()); s.setEmail(dto.getEmail().trim().toLowerCase()); s.setAge(dto.getAge()); return s; }
    public StudentResponseDto toResponseDto(Student e){ StudentResponseDto d=new StudentResponseDto(); d.setId(e.getId()); d.setFirstName(e.getFirstName()); d.setLastName(e.getLastName()); d.setEmail(e.getEmail()); d.setAge(e.getAge()); d.setCreatedAt(e.getCreatedAt()); return d; }
    public void applyPartialUpdate(Student e, StudentUpdateDto d){ if(d.getFirstName()!=null)e.setFirstName(d.getFirstName().trim()); if(d.getLastName()!=null)e.setLastName(d.getLastName().trim()); if(d.getEmail()!=null)e.setEmail(d.getEmail().trim().toLowerCase()); if(d.getAge()!=null)e.setAge(d.getAge()); }
}
