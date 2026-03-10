package com.example.javaeelab5.mapper;
import com.example.javaeelab5.dto.user.*; import com.example.javaeelab5.entity.User;
import org.springframework.stereotype.Component;
@Component
public class UserMapper {
    public User toEntity(UserRegistrationDto dto){ User u=new User(); u.setUsername(dto.getUsername().trim()); u.setEmail(dto.getEmail().trim().toLowerCase()); u.setPassword(dto.getPassword()); u.setAge(dto.getAge()); return u; }
    public UserResponseDto toResponseDto(User e){ UserResponseDto d=new UserResponseDto(); d.setId(e.getId()); d.setUsername(e.getUsername()); d.setEmail(e.getEmail()); d.setAge(e.getAge()); return d; }
}
