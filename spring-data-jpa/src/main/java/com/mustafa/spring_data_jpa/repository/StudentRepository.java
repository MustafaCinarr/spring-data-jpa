package com.mustafa.spring_data_jpa.repository;


import com.mustafa.spring_data_jpa.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer> {

    // HQL : sınıfın ismi ve değişken isimleri kullanırak sorgular yazılır
    // SQL : tablo ismi ve tablo içerisindeki kolon isimleri ile sorgular yzılır


    @Query(value = "select * from student", nativeQuery = true)
    List<Student> findAllStudents();

    @Query(value = "from Student s Where s.id = :studentId")
    Student findStudentById(Integer studentId);


}
