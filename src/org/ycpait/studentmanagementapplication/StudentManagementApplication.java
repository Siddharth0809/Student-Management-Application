package org.ycpait.studentmanagementapplication;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Stream;

import org.ycpait.studentmanagementapplication.Entity.Student;
import org.ycpait.studentmanagementapplication.Exception.StudentNotFoundException;
import org.ycpait.studentmanagementapplication.dao.impl.StudentDaoImpl;

public class StudentManagementApplication {
	

	public static void main(String[] args) {
		
		
		System.out.println("Number of Students registered are :"+Student.getCount());
		
//		Student[] students = new Student[2];
		
		StudentDaoImpl dao = new StudentDaoImpl();
		int choice = 0;

		
		Scanner sc=new Scanner(System.in);
		do {
			System.out.println("Welcome to Student Management App:");
			System.out.println("==================================");
			System.out.println("1. Register new Student");
			System.out.println("2. Display Details");
			System.out.println("3. Search Student By RollNumber");
			System.out.println("4. Delete Student By Rollnumber");
			System.out.println("5. Sort Students By marks");
			System.out.println("6. Sort Students By name");
			System.out.println("7. Find Student who scored more than 90 ");
			System.out.println("8. Find Student`s Names who scored more than 90 ");
			
			System.out.println("-1. Exit");
			System.out.println("Enter your choice:");
			choice = sc.nextInt();
			
			
			switch (choice) {
			case 1: {
				System.out.println("Enter Your Name: ");
				String name = sc.next();
				System.out.println("Emter Marks : ");
				float marks = sc.nextFloat();
				List<String> subjects = new ArrayList<String>();
				
				subjects.add("Java");
				subjects.add("Spring");
				Student s = new Student(name,marks,subjects);
				dao.save(s);
				
				
				break;

			}
			case 2: {
				
				for(Student stu : dao.findAll())
					if(stu!=null)
					//s.display();
					System.out.println(stu);
				break;
			}
			case 3:{
				System.out.println("Enter Your RollNumber: ");
				int r = sc.nextInt();
				
				try {
					Student searchStudent = dao.findOne(r);
					System.out.println(searchStudent);
				} catch (StudentNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				break;
				
			}
			case 4:{
				
				System.out.print("Enter Roll Number to Delete: ");
                int rollnumber = sc.nextInt();
                

                Student deleteStudent;
				try {
					deleteStudent = dao.findForDelete(rollnumber);
					System.out.println(deleteStudent);
				} catch (StudentNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
                
                break;
				
			}
			
			case 5: {
				System.out.println("List of Sorted Students By Marks is");
				
				Collections.sort(dao.findAll());
				for(Student stu : dao.findAll()) {
					if(stu != null) {
						System.out.println(stu);
					}
					
				}
				break;
			}
			
			case 6: 
				System.out.println("List of Sorted Students By name is");
				
				Collections.sort(dao.findAll(),(s1,s2)->s1.getName().compareTo(s2.getName()));
				for(Student stu : dao.findAll()) {
					if(stu != null) 
						System.out.println(stu);
					
					
				}
				break;
			case 7: 
				System.out.println(" Student who scored more than 90 ");
//				Stream<Student> Topstudents = dao.findAll().stream();
//				Stream<Student> filteredStudent = Topstudents.filter(s->s.getMarks()>90);
//				List<Student> li = filteredStudent.toList();
//				System.out.println(li);
				
				List<Student> li = dao.findAll().stream()
							 .filter(s->s.getMarks()>90)
							 .toList();
				System.out.println(li);
				break;
				
			case 8: 
				System.out.println(" Student`s name who scored more than 90 ");
				
				 
				List<String> TopScoringStudentNames =dao.findAll().stream()
							 .filter(stu->stu.getMarks()>90)
							 .map(st-> st.getName())
							 .toList();
							 
				TopScoringStudentNames.forEach(n-> System.out.println(n));
				
				break;
				
			
			case -1: {
					
				break;
			} 
			default:
				System.out.println("Select correct choice");
				break;
			}
		}while(choice!=-1);
		System.out.println("Program Exit Successful");
		
		/*New AddOn(For More Good Implementation
		 * studemtmanagementapp

				- to be able to find students who have learnt subject "Java" and 
				"Spring" and scored more than 90 client wants to add following feature in 
				studemtmanagementapp

				- to be able to find top 3 scorer students who have learnt subject "Java" and "Spring"
		 */
	}
}
