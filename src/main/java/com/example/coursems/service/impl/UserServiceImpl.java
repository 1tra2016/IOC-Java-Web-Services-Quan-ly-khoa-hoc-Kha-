package com.example.coursems.service.impl;

import com.example.coursems.config.security.user.CustomUserDetails;
import com.example.coursems.dto.user.ChangePasswordUserDTO;
import com.example.coursems.dto.user.UpdateRoleUserDTO;
import com.example.coursems.dto.user.UpdateUserDTO;
import com.example.coursems.entity.User;
import com.example.coursems.entity.enums.Role;
import com.example.coursems.exception.exceptions.BadRequestException;
import com.example.coursems.exception.exceptions.DuplicateResourceException;
import com.example.coursems.exception.exceptions.ResourceNotFoundException;
import com.example.coursems.repository.UserRepository;
import com.example.coursems.service.IUserService;
import com.example.coursems.utils.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements IUserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Page<User> getAllUsers(Pageable pageable, Role role, Boolean status) {
        if (role != null && status != null) {
            return userRepository.findByRoleAndIsActive(role, status, pageable);
        }
        if (role != null) {
            return userRepository.findByRole(role, pageable);
        }
        if (status != null) {
            return userRepository.findByIsActive(status, pageable);
        }
        return userRepository.findAll(pageable);
    }

    @Override
    public User getUserById(Integer userId) {
        return userRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User không tồn tại"));
    }

    @Override
    public User getTeacherById(Integer teacherId) {
        User teacher = getUserById(teacherId);
        if(teacher.getRole() != Role.ROLE_TEACHER) throw new BadRequestException("Tìm thấy user, nhưng không có role teacher");
        return teacher;
    }

    @Override
    public void deleteUser(Integer userId) {
        User user = getUserById(userId);
        checkOtherAdmin(userId);
        if(user.getIsActive()) throw new BadRequestException("Chỉ có thể xóa user đã vô hiệu hóa");
        userRepository.delete(user);
    }

    @Override
    public void updateUserRole(Integer userId, UpdateRoleUserDTO dto) {
        checkOtherAdmin(userId);
        User user = getUserById(userId);
        user.setRole(dto.getRole());
        user.setUpdatedAt(LocalDateTime.now());
    }

    @Override
    public void updateUserStatus(Integer userId, Boolean isActive) {
        checkOtherAdmin(userId);
        User user = getUserById(userId);
        user.setIsActive(isActive);
        user.setUpdatedAt(LocalDateTime.now());
    }

    // ================= ADMIN / OWNER =================

    @Override
    public User updateProfile(Integer userId, UpdateUserDTO dto) {
        checkOtherAdmin(userId);
        User user = getUserById(userId);

        Integer currentUserId = SecurityUtils.getCurrentUserId();
        if (user.getRole() == Role.ROLE_ADMIN && !user.getUserId().equals(currentUserId)) {
            throw new BadRequestException("Không thể sửa thông tin của admin khác");
        }

        if (dto.getFullName() != null) user.setFullName(dto.getFullName());

        if (dto.getEmail() != null && !dto.getEmail().equals(user.getEmail())) {
            if (userRepository.existsByEmail(dto.getEmail())) throw new DuplicateResourceException("Email đã tồn tại");
            user.setEmail(dto.getEmail());
        }

        user.setUpdatedAt(LocalDateTime.now());
        return user;
    }

    @Override
    public void changePassword(Integer userId, ChangePasswordUserDTO dto) {
        checkOtherAdmin(userId);
        User user = getUserById(userId);

        // check password cũ
        if (!passwordEncoder.matches(dto.getOldPassword(), user.getPasswordHash())) {
            throw new BadRequestException("Mật khẩu cũ không đúng");
        }

        if(dto.getOldPassword().equals(dto.getNewPassword())) {
            throw new DuplicateResourceException("Mật khẩu mới không được trùng mật khẩu cũ");
        }

        if (!dto.getNewPassword().equals(dto.getConfirmPassword())) {
            throw new BadRequestException("Xác nhận mật khẩu không khớp");
        }

        // set password mới
        user.setPasswordHash(passwordEncoder.encode(dto.getNewPassword()));
        user.setUpdatedAt(LocalDateTime.now());
    }

    private void checkOtherAdmin(Integer userId){
        CustomUserDetails currentUser = SecurityUtils.getCurrentUser();
        if(currentUser.getRole() != Role.ROLE_ADMIN) return;
        if(!userId.equals(currentUser.getId())) throw new AccessDeniedException("Không được thay đổi thôn tin Admin khác");
    }
}
