package com.mustafa.spring_data_jpa.services;

import com.mustafa.spring_data_jpa.dto.DtoAddress;

public interface IAddressService {

    public DtoAddress findAddressById(Long id);
}
