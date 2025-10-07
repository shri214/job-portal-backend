package com.jobPortal.jobPortal.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PagedApiResponse<T> {
    private boolean success;
    private String message;
    private List<T> data;
    private PaginationInfo pagination;

    @Data
    @Builder
    public static class PaginationInfo {
        private int currentPage;
        private int pageSize;
        private long totalElements;
        private int totalPages;
        private boolean hasNext;
        private boolean hasPrevious;
    }
}
