package com.example.coursems.dto.course;

import com.example.coursems.entity.enums.StatusCourse;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Data
@Slf4j
public class UpdateCourseStatusDTO {

    @NotNull(message = "Trạng thái không được để trống")
    private StatusCourse status;
}