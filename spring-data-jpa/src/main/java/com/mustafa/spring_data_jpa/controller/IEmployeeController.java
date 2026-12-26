package com.mustafa.spring_data_jpa.controller;

import com.mustafa.spring_data_jpa.dto.DtoEmployee;

import java.util.List;

public interface IEmployeeController {

    public List<DtoEmployee> findAllEmployees();
}
