package com.example.coursems.service;

import com.example.coursems.dto.user.ChangePasswordUserDTO;
import com.example.coursems.dto.user.UpdateRoleUserDTO;
import com.example.coursems.dto.user.UpdateUserDTO;
import com.example.coursems.entity.User;
import com.example.coursems.entity.enums.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IUserService {
    // admin role
    Page<User> getAllUsers(Pageable pageable, Role role, Boolean status);

    User getUserById(Integer userId);
    User getTeacherById(Integer teacherId);

    void deleteUser(Integer userId);

    void updateUserRole(Integer userId, UpdateRoleUserDTO dto);

    void updateUserStatus(Integer userId, Boolean isActive);


    // owner or admin
    User updateProfile(Integer userId, UpdateUserDTO dto);
    void changePassword(Integer userId, ChangePasswordUserDTO dto);
}
