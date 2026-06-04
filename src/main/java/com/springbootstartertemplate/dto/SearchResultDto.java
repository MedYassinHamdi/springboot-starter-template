package com.springbootstartertemplate.dto;

import java.io.Serializable;
import java.util.List;

import lombok.Data;

@Data
public class SearchResultDto<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    private long totalRecords;
    private List<T> data;
}
