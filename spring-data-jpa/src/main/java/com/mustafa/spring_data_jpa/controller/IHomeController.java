package com.mustafa.spring_data_jpa.controller;

import com.mustafa.spring_data_jpa.dto.DtoHome;

public interface IHomeController {

    public DtoHome findHomeById(Long id);

}
