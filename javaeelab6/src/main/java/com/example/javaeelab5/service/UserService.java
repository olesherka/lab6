package com.example.javaeelab5.service;
import com.example.javaeelab5.dto.user.*; import com.example.javaeelab5.entity.User;
import com.example.javaeelab5.exception.*; import com.example.javaeelab5.mapper.UserMapper; import com.example.javaeelab5.repository.UserRepository;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service @Transactional
public class UserService {
    private final UserRepository userRepository; private final UserMapper userMapper;
    public UserService(UserRepository userRepository, UserMapper userMapper){ this.userRepository=userRepository; this.userMapper=userMapper; }
    public UserResponseDto register(UserRegistrationDto dto){ String email=dto.getEmail().trim().toLowerCase(); if(userRepository.existsByEmail(email)) throw new DuplicateUserEmailException(email); dto.setEmail(email); return userMapper.toResponseDto(userRepository.save(userMapper.toEntity(dto))); }
    @Transactional(readOnly=true) public UserResponseDto getById(Long id){ return userMapper.toResponseDto(userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id))); }
}
