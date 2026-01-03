package org.ycpait.studentmanagementapplication.Entity;


import java.io.Serializable;
import java.util.Comparator;
import java.util.List;

public class Student implements Serializable , Comparable<Student> {
		private static int count;
		
		//attributes OR Instance Variables
		private int rollNumber;
		private String name;
		private float marks;
		private List<String> subjects;
		
		//method definition
		//instance method
		void display(){
			System.out.println(this.name);//(s.name)
			System.out.println(this.rollNumber);
			System.out.println(this.marks);
		}
		public int getRollNumber() {
			return rollNumber;
		}
		public void setRollNumber(int rollNumber) {
			this.rollNumber = rollNumber;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public float getMarks() {
			return marks;
		}
		public void setMarks(float marks) {
			this.marks = marks;
		}
		
		//method overloading
		void display(String format) {
			
			System.out.println("RollNumber \t Name \t  Marks \t Subjects");
			for (int i = 0; i <= 60; i++)
				System.out.print(format);
			
			System.out.println();
			System.out.println(this.rollNumber+"   \t      "+this.name+" \t      "+this.marks +" \t      "+ this.subjects);
		}
		
		@Override
		//method overriding
		//this method should return String Which is useful information about this object
		
		public String toString() {
			return this.rollNumber + " " + this.name+ " "+ this.marks+ " " + this.subjects;
		}
		
		public static int getCount() {
			return count;
		}
		
//		void accept(int rollNumber,String name,float marks) {
//			this.rollNumber=rollNumber;
//			this.name=name;
//			this.marks=marks;
//		}
		
//		public Student(){
//			this.name="Guest";
//			this.rollNumber=1;
//			this.marks=96.8f;
//		}
		
		public Student(String name, float marks , List<String>subjects) {
			
			count++;
			this.rollNumber=count;
			this.name=name;
			this.marks=marks;
			this.subjects=subjects;
		}
public List<String> getSubjects() {
			return subjects;
		}
		public void setSubjects(List<String> subjects) {
			this.subjects = subjects;
		}
@Override
public int compareTo(Student o) {
	// TODO Auto-generated method stub
	return (int) (marks - o.marks);
}

@Override
//This method is directly Coming from Object Super class 
public int hashCode() {
	return 0;
}
@Override
public boolean equals(Object o) {
	Student s = (Student) o;//down casting
	return this.name.equals(s.name);
}
}

