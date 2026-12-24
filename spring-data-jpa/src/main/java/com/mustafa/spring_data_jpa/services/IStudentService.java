package com.mustafa.spring_data_jpa.services;

import com.mustafa.spring_data_jpa.dto.DtoStudent;
import com.mustafa.spring_data_jpa.dto.DtoStudentIU;
import com.mustafa.spring_data_jpa.entities.Student;

import java.util.List;
import java.util.Optional;

public interface IStudentService {

    public DtoStudent saveStudent(DtoStudentIU student);

    public List<DtoStudent> getAllStudents();

    public DtoStudent getStudentById(Integer id);

    public void deleteStudent(Integer id);

    public DtoStudent updateStudent(Integer id, DtoStudentIU dtoStudentIU);
}
