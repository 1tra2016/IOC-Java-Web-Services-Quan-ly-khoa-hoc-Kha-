package com.example.coursems.dto.course;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Data
@Slf4j
public class CourseInforDTO {

    @NotBlank(message = "Tiêu đề không được để trống")
    @Size(min = 5, max = 255, message = "Tiêu đề phải từ 5 đến 255 ký tự")
    private String title;

    @NotBlank(message = "Mô tả không được để trống")
    @Size(min = 10, message = "Mô tả phải ít nhất 10 ký tự")
    private String description;

    @NotNull(message = "Giảng viên không được để trống")
    private Integer teacherId;

    @NotNull(message = "Giá không được để trống")
    @PositiveOrZero(message = "Giá phải >= 0")
    private Double price;

    @NotNull(message = "Thời lượng không được để trống")
    @PositiveOrZero(message = "Thời lượng phải >= 0")
    @Max(value = 999, message = "Thời lượng không lớn hơn 999")
    private Integer durationHours;

}