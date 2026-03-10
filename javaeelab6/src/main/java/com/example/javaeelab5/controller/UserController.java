package com.example.javaeelab5.controller;
import com.example.javaeelab5.dto.user.*; import com.example.javaeelab5.service.UserService;
import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService){ this.userService=userService; }
    @PostMapping("/register") public ResponseEntity<UserResponseDto> register(@Valid @RequestBody UserRegistrationDto dto){ return ResponseEntity.status(HttpStatus.CREATED).body(userService.register(dto)); }
    @GetMapping("/{id}") public ResponseEntity<UserResponseDto> getById(@PathVariable Long id){ return ResponseEntity.ok(userService.getById(id)); }
}
