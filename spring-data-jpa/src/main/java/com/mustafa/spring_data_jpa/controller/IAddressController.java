package com.mustafa.spring_data_jpa.controller;

import com.mustafa.spring_data_jpa.dto.DtoAddress;

public interface IAddressController {

    public DtoAddress findAddressById(Long id);

}
