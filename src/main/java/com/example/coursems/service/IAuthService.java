package com.example.coursems.service;

import com.example.coursems.dto.response.JwtResponse;
import com.example.coursems.dto.user.LoginDTO;
import com.example.coursems.dto.user.RegisterDTO;
import com.example.coursems.dto.user.UserResponse;
import org.springframework.stereotype.Service;


public interface IAuthService {
    UserResponse register(RegisterDTO req);
    JwtResponse login (LoginDTO req);
}
