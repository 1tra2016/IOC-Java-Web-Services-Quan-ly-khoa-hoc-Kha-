package com.example.coursems.service.impl;


import com.example.coursems.dto.response.JwtResponse;
import com.example.coursems.dto.user.LoginDTO;
import com.example.coursems.dto.user.RegisterDTO;
import com.example.coursems.dto.user.UserResponse;
import com.example.coursems.entity.User;
import com.example.coursems.entity.enums.Role;
import com.example.coursems.exception.exceptions.DuplicateResourceException;
import com.example.coursems.exception.exceptions.InvalidPasswordException;
import com.example.coursems.exception.exceptions.ResourceNotFoundException;
import com.example.coursems.mapper.UserMapper;
import com.example.coursems.repository.UserRepository;
import com.example.coursems.config.security.jwt.JwtProvider;
import com.example.coursems.service.IAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements IAuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final UserMapper userMapper;

    @Override
    public UserResponse register(RegisterDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) throw new DuplicateResourceException("Email đã tồn tại");
        if (userRepository.existsByUsername(dto.getUsername())) throw new DuplicateResourceException("Username đã tồn tại");

        User user = userMapper.toEntity(dto);

        user.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        user.setIsActive(true);
        user.setRole(Role.ROLE_STUDENT);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(null);

        user = userRepository.save(user);
        return userMapper.toResponseDTO(user);
    }

    @Override
    public JwtResponse login(LoginDTO req) {
        User user = userRepository.findByUsername(req.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("User không tồn tại"));

        if (!passwordEncoder.matches(req.getPassword(), user.getPasswordHash())) throw new InvalidPasswordException("Sai mật khẩu");
        String accessToken = jwtProvider.generateToken(user.getUsername());
        return new JwtResponse(
                accessToken,
                "Bearer",
                user.getUsername()
        );
    }
}