package com.springbootstartertemplate.service.impl;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;

import com.springbootstartertemplate.dto.FiltersDto;
import com.springbootstartertemplate.response.ResponseCode;

public abstract class CommonService {

    protected static final String INTERNAL_ERROR_MESSAGE = ResponseCode.ERROR.getMessage();
    protected static final String INTERNAL_ERROR_CODE    = ResponseCode.ERROR.getCode();

    /**
     * Converts FiltersDto into a Spring Data Pageable.
     * Falls back to a single page of Integer.MAX_VALUE rows when pageSize is null.
     */
    protected Pageable getPageable(FiltersDto filtersDto) {
        Direction sortOrder = Direction.DESC;
        if (Direction.ASC.name().equalsIgnoreCase(filtersDto.getSortOrder())) {
            sortOrder = Direction.ASC;
        }
        if (filtersDto.getPageSize() != null) {
            return PageRequest.of(filtersDto.getPageNo(), filtersDto.getPageSize(),
                    sortOrder, filtersDto.getSortColumn());
        }
        return PageRequest.of(0, Integer.MAX_VALUE, sortOrder, filtersDto.getSortColumn());
    }

    protected Long getLongValue(String value) {
        return value != null ? Long.valueOf(value) : null;
    }

    protected String getStringValue(String value) {
        return value != null ? value.toLowerCase() : null;
    }
}
