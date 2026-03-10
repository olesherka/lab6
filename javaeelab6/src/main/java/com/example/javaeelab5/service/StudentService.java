package com.example.javaeelab5.service;

import com.example.javaeelab5.dto.student.*;
import com.example.javaeelab5.entity.Student;
import com.example.javaeelab5.exception.*;
import com.example.javaeelab5.mapper.StudentMapper;
import com.example.javaeelab5.repository.StudentRepository;
import com.example.javaeelab5.Specifications.StudentSpecification;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentService(StudentRepository studentRepository, StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    public StudentResponseDto create(StudentCreateDto dto) {
        String email = dto.getEmail().trim().toLowerCase();
        if (studentRepository.existsByEmail(email)) throw new DuplicateStudentEmailException(email);
        dto.setEmail(email);
        return studentMapper.toResponseDto(studentRepository.save(studentMapper.toEntity(dto)));
    }

    public StudentResponseDto update(Long id, StudentUpdateDto dto) {
        Student s = studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException(id));

        if (dto.getEmail() != null) {
            String email = dto.getEmail().trim().toLowerCase();
            if (studentRepository.existsByEmailAndIdNot(email, id)) throw new DuplicateStudentEmailException(email);
            dto.setEmail(email);
        }

        studentMapper.applyPartialUpdate(s, dto);
        return studentMapper.toResponseDto(studentRepository.save(s));
    }

    @Transactional(readOnly = true)
    public StudentResponseDto getById(Long id) {
        return studentMapper.toResponseDto(
                studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException(id))
        );
    }

    // Старый метод можешь оставить (если где-то используется)
    @Transactional(readOnly = true)
    public List<StudentResponseDto> getAll() {
        return studentRepository.findAll().stream().map(studentMapper::toResponseDto).toList();
    }

    // Новый метод: пагинация + фильтр
    @Transactional(readOnly = true)
    public Page<StudentResponseDto> getAll(
            String name,
            String email,
            int page,
            int size,
            String sortBy,
            String direction
    ) {
        Sort sort = Sort.by(Sort.Direction.fromString(direction), sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);

        Specification<Student> spec = Specification.where(null);

        if (name != null && !name.isBlank()) {
            spec = spec.and(StudentSpecification.nameLike(name.trim()));
        }
        if (email != null && !email.isBlank()) {
            spec = spec.and(StudentSpecification.emailEquals(email.trim()));
        }

        return studentRepository.findAll(spec, pageable)
                .map(studentMapper::toResponseDto);
    }

    public void delete(Long id) {
        if (!studentRepository.existsById(id)) throw new StudentNotFoundException(id);
        studentRepository.deleteById(id);
    }
}