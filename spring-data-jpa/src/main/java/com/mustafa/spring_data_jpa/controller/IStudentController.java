package com.mustafa.spring_data_jpa.controller;

import com.mustafa.spring_data_jpa.dto.DtoStudent;
import com.mustafa.spring_data_jpa.dto.DtoStudentIU;
import com.mustafa.spring_data_jpa.entities.Student;

import java.util.List;
import java.util.Optional;

public interface IStudentController {

    public DtoStudent saveStudent(DtoStudentIU dtoStudentIU);

    public List<DtoStudent> getAllStudents();

    public DtoStudent getStudentById(Integer id);

    public void deleteStudent(Integer id);

    public DtoStudent updateStudent(Integer id, DtoStudentIU dtoStudentIU);
}
