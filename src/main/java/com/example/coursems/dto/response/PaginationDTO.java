package com.example.coursems.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PaginationDTO {
    private int currentPage;
    private int pageSize;
    private int totalPages;
    private long totalItems;
}