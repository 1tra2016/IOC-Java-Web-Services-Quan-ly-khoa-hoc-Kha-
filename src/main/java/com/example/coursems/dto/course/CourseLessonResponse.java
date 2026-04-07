package com.example.coursems.dto.course;

import com.example.coursems.dto.lesson.LessonSummaryResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CourseLessonResponse {
    CourseSummaryResponse courseSummaryResponse;
    List<LessonSummaryResponse> lessonResponseList;
}
