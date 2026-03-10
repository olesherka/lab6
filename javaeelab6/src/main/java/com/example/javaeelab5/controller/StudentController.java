package com.example.javaeelab5.controller;
import com.example.javaeelab5.dto.student.*; import com.example.javaeelab5.service.StudentService;
import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.data.domain.Page;

@RestController @RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService){ this.studentService=studentService; }
    @PostMapping public ResponseEntity<StudentResponseDto> create(@Valid @RequestBody StudentCreateDto dto){ return ResponseEntity.status(HttpStatus.CREATED).body(studentService.create(dto)); }
    @PatchMapping("/{id}") public ResponseEntity<StudentResponseDto> update(@PathVariable Long id, @Valid @RequestBody StudentUpdateDto dto){ return ResponseEntity.ok(studentService.update(id, dto)); }
    @GetMapping("/{id}") public ResponseEntity<StudentResponseDto> getById(@PathVariable Long id){ return ResponseEntity.ok(studentService.getById(id)); }

    @GetMapping
    public ResponseEntity<Page<StudentResponseDto>> getAll(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String email,

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction
    ) {
        return ResponseEntity.ok(studentService.getAll(name, email, page, size, sortBy, direction));
    }    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ studentService.delete(id); return ResponseEntity.noContent().build(); }
}
