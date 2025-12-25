package com.demo.service;

import java.util.List;

import com.demo.beans.Student;
import com.demo.exception.NoNegativeMarksException;
import com.demo.exception.StudentExistsException;
import com.demo.exception.StudentNotCreatedException;
import com.demo.exception.StudentNotFoundException;

public interface StudentService {

	void addStudent() throws StudentNotCreatedException, StudentExistsException, StudentNotFoundException ;

	void displayAll();

	//void writedata();

	//void readData();

	Student searchById(int id) throws StudentNotFoundException;

	List<Student> searchByName(String nm) throws StudentNotFoundException;

	boolean deleteById(int id) throws StudentNotFoundException;

	boolean updateStudent(int id, float m1, float m2, float m3) throws StudentNotFoundException;

	void sortByName();

}
