package com.mustafa.spring_data_jpa.controller;

import com.mustafa.spring_data_jpa.dto.DtoCustomer;

public interface ICustomerController {

    public DtoCustomer findCustomerById(Long id);
}
