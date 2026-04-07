package com.example.coursems.mapper;

import com.example.coursems.dto.response.PageResponse;
import com.example.coursems.dto.response.PaginationDTO;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class ResponseMapper {
    public static <T, R> PageResponse<R> buildPageResponse(Page<T> page, Function<T, R> mapper) {
        return PageResponse.<R>builder()
                .items(page.getContent().stream().map(mapper).toList())
                .pagination(PaginationDTO.builder()
                        .currentPage(page.getNumber() + 1)
                        .pageSize(page.getSize())
                        .totalPages(page.getTotalPages())
                        .totalItems(page.getTotalElements())
                        .build())
                .build();
    }
}
