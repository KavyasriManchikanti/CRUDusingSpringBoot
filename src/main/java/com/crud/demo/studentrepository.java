package com.crud.demo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface studentrepository extends JpaRepository<studentEntity,Integer>{

	List<studentEntity> findAllByDepartment(String department);

	List<studentEntity> findAllByStudentName(String name);

	List<studentEntity> findAllByStudentNameAndDepartment(String studentName, String department);

	
	
}
