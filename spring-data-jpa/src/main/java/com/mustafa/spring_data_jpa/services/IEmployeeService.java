package com.mustafa.spring_data_jpa.services;

import com.mustafa.spring_data_jpa.dto.DtoEmployee;

import java.util.List;

public interface IEmployeeService {

    public List<DtoEmployee> findAllEmployees();
}
