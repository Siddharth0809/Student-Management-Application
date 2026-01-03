package org.ycpait.studentmanagementapplication.dao.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.ycpait.studentmanagementapplication.Entity.Student;
import org.ycpait.studentmanagementapplication.Exception.StudentNotFoundException;

public class StudentDaoImpl {

	List<Student> students;
	public StudentDaoImpl() {
		this.students = new ArrayList<Student>();
	}
	public void save(Student s) {
		this.students.add(s);
	}
	
	public List<Student> findAll(){
		return students;
	}
	public Student findOne(int rollnumber) throws StudentNotFoundException{
		//Searching student in Array
//		for(Student foundStudent : students) {
//			if(foundStudent != null) {
//				//if student roll number from array is equal to Accepted rollnumber
//				if(foundStudent.getRollNumber() == rollnumber) {
//					return foundStudent;
//				}
//			}
//		}
		
			StudentNotFoundException e = 
					new StudentNotFoundException
					("Student with rollnumber "+ rollnumber + " is 2Not found");
			return this.students.stream()
					.filter(s->s.getRollNumber() == rollnumber)
					.findFirst()
					.orElseThrow(()->e);
				//throw e;
			
		}
	
	public Student findForDelete(int rollnumber) throws StudentNotFoundException{
		//Searching student in Array
		Iterator<Student> i = students.iterator();
        while (i.hasNext()) {
            Student s = i.next();
            if (s.getRollNumber() == rollnumber) {
                i.remove();
                System.out.println("Student deleted successfully.");
                return s;
            }
        }

        
            System.out.println("No student found with roll number: " + rollnumber);
        
		
			StudentNotFoundException e = 
					new StudentNotFoundException
					("Student with rollnumber "+ rollnumber + " is 2Not found");
				throw e;
			
		}
	}

