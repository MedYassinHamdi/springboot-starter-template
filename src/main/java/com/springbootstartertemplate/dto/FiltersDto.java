package com.springbootstartertemplate.dto;

import java.util.Map;

import lombok.Data;

@Data
public class FiltersDto {

    private String sortColumn;
    private String sortOrder;
    private Integer pageNo;
    private Integer pageSize;
    private Map<String, String> criterias;
}
