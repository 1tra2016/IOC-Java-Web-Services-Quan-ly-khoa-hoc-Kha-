package com.example.coursems.dto.lesson;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Data
@Slf4j
public class CreateLessonDTO {

    @NotBlank(message = "Tiêu đề không được để trống")
    @Size(max = 255, message = "Tiêu đề tối đa 255 ký tự")
    private String title;

    @Size(max = 500, message = "URL nội dung tối đa 500 ký tự")
    @Pattern(regexp = "^(http|https)://.*$", message = "URL phải đúng định dạng http hoặc https")
    private String contentUrl;

    @Size(max = 5000, message = "Nội dung text tối đa 5000 ký tự")
    private String textContent;

    @NotNull(message = "Thứ tự bài học không được để trống")
    @Min(value = 1, message = "Thứ tự phải >= 1")
    private Integer orderIndex;
}
