package com.mustafa.spring_data_jpa.services;

import com.mustafa.spring_data_jpa.dto.DtoHome;

public interface IHomeService {

    public DtoHome findHomeById(Long id);

}
