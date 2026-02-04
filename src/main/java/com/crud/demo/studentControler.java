package com.crud.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/student")
public class studentControler {
	@Autowired
	studentService service;

	
	@GetMapping("/get") 
	public List<studentEntity> getStudent(){
		return service.getStudents(); 
	}
	@PostMapping("/add")
	public String addStudent(@RequestBody studentEntity entity) {
		service.addStudent(entity);
		return "successfully added";
	}

	
	  @PutMapping("/update/{id}") public String updateStudent(@PathVariable Integer
	  id, @RequestBody studentEntity updatedStudent) { 
		  service.updateStudent(id,updatedStudent); 
		  return "Student updated successfully"; 
	  }
	  @PatchMapping("/partialUpdate/{id}") public String update(@PathVariable Integer
			  id, @RequestBody studentEntity updatedStudent) { 
				  service.update(id,updatedStudent); 
				  return "Student updated successfully"; 
			  }
	 
	
	@DeleteMapping("/delete/{id}")
	public String deletestudent(@PathVariable Integer id) {
		service.deleteStudent(id);
		return "successfully deleted";
	}
	
	@GetMapping("/filterByDepartment/{department}")
	public List<studentEntity> getRecordsByDepartment( @PathVariable String department){
		List<studentEntity> listt=service.filterByDept(department);
		return listt;
	}
	
	@GetMapping("/filterByName/{studentName}")
	public List<studentEntity> filterByStudentName(@PathVariable String studentName){
		return service.filterByName(studentName);
	}
	@GetMapping("/filterByNameAndDept/{studentName}/{department}")
	public List<studentEntity> filterByNameAndDepartment(@PathVariable String studentName,@PathVariable String department){
		return service.filterByNameAndDepartment(studentName, department);
	}
	@GetMapping("/filterByEvenId")
	public List<studentEntity> filter(){
		return service.filterByEvenId();
	}

}
