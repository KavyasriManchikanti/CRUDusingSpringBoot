package com.crud.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class studentService {
	@Autowired 
	studentrepository repo;
	//INSERT
	public void addStudent(studentEntity student) {
		if (student.getStudentName() == null || student.getStudentName().isEmpty() ||
		        student.getDepartment() == null || student.getDepartment().isEmpty()) {
		        throw new invalidStudentdata("student id,name and department all are required");
		    }
		repo.save(student);
	}
	
	//DELETE
	
	public void deleteStudent(int id) {
		studentEntity entity=repo.findById(id).orElseThrow(() ->
        new studentNotFoundException("Student not found with id " + id));
		
		repo.deleteById(id);
	}

	
	  public void updateStudent(int id, studentEntity studentName) {
      studentEntity entity=repo.findById(id).orElseThrow(() ->
      new studentNotFoundException("Student not found with id " + id)
  );
	  entity.setStudentName(studentName.studentName);
	  entity.setDepartment(studentName.department); 
	  repo.save(entity);
	  }
	  
	  public void update(int id, studentEntity updates) {
	      studentEntity student=repo.findById(id).orElseThrow(() ->
          new studentNotFoundException("Student not found with id " + id)
      );
	      if (updates.getStudentName()!=null) {
	          student.setStudentName(updates.studentName);
	      }
	      if (updates.getDepartment()!=null) {
	          student.setDepartment(updates.department);
	      } 
		  repo.save(student);
		  }
	 

	
	  //GET DETAILS
	public List<studentEntity> getStudents() {
		List<studentEntity> l= repo.findAll();
		return l;
		
	}
	
	//FILTERING BY DEPARTMENT NAME
	public List<studentEntity> filterByDept(String department) {
		List<studentEntity> l=repo.findAllByDepartment(department);
		if(l.isEmpty()) {
			throw new NoSuchStudentPresent("There is no student with this filter value");
		}
		return l;
	}
	
	//FILTER BY STUDENT NAME
	public List<studentEntity> filterByName(String name){
		List<studentEntity> l=repo.findAllByStudentName(name);
		return l;
	}
	
	public List<studentEntity> filterByNameAndDepartment(String studentName,String department){
		List<studentEntity> l=repo.findAllByStudentNameAndDepartment(studentName,department);
		return l;
	}
	
	public List<studentEntity> filterByEvenId(){
		List<studentEntity> l=repo.findAll();
		return l.stream()
	            .filter(s -> s.getId() % 2 == 0)
	            .toList();
	}
}
