package com.mustafa.spring_data_jpa.repository;

import com.mustafa.spring_data_jpa.entities.Home;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HomeRepository extends JpaRepository<Home, Long> {


}
