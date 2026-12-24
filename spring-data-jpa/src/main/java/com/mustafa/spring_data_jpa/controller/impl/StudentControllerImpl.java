package com.mustafa.spring_data_jpa.controller.impl;

import com.mustafa.spring_data_jpa.controller.IStudentController;
import com.mustafa.spring_data_jpa.dto.DtoStudent;
import com.mustafa.spring_data_jpa.dto.DtoStudentIU;
import com.mustafa.spring_data_jpa.entities.Student;
import com.mustafa.spring_data_jpa.services.IStudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/rest/api/student")
public class StudentControllerImpl implements IStudentController {

    @Autowired
    private IStudentService studentService;

    @PostMapping(path = "/save")
    @Override
    public DtoStudent saveStudent(@RequestBody @Valid DtoStudentIU dtoStudentIU) {

        return studentService.saveStudent(dtoStudentIU);
    }

    @GetMapping(path = "/list")
    @Override
    public List<DtoStudent> getAllStudents() {

        return studentService.getAllStudents();
    }

    @GetMapping(path = "/list/{id}")
    @Override
    public DtoStudent getStudentById(@PathVariable Integer id) {

        return studentService.getStudentById(id);
    }

    @DeleteMapping(path = "/delete/{id}")
    @Override
    public void deleteStudent(@PathVariable Integer id) {

        studentService.deleteStudent(id);
    }

    @PutMapping(path = "/update/{id}")
    @Override
    public DtoStudent updateStudent(@PathVariable Integer id,@RequestBody DtoStudentIU dtoStudentIU) {

        return studentService.updateStudent(id, dtoStudentIU);
    }
}
