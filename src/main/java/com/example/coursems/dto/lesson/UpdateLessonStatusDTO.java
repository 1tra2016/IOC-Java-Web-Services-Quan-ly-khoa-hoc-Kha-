package com.example.coursems.dto.lesson;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Data
@Slf4j
public class UpdateLessonStatusDTO {
    @NotNull
    private Boolean isPublic;
}
