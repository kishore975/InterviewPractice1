package com.practice.AaaaaInterviewPractice.comp;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Comparatorable1 {
	
	public static void main(String[] args) {
		
		Comparator<Integer> iCom= new Comparator<Integer>() {
			@Override
			public int compare(Integer o1, Integer o2) {
				return Integer.compare(o1, o2);
			}
		};
		
		Comparator<String> sCom= new Comparator<String>() {
			@Override
			public int compare(String o1, String o2) {
				return o1.compareTo(o2);
			}
		};
		
		Comparator<Double> dCom= new Comparator<Double>() {
			@Override
			public int compare(Double o1, Double o2) {
				return Double.compare(o1, o2);
			}
		};
		
		Integer[] id= {32,12,56,98};
		String[] name= {"one","two","three","four"};
		Double[] salary= {12000.0, 16000.0, 13000.0, 51000.0};
		
		List<Integer> ids=Arrays.asList(id);
		List<String> names=Arrays.asList(name);
		List<Double> salaries=Arrays.asList(salary);
		
		System.out.println(ids);
		Collections.sort(ids);
		System.out.println(ids);
		System.out.println(names);
		Collections.sort(names);
		System.out.println(names);
		System.out.println(salaries);
		Collections.sort(salaries);
		System.out.println(salaries);
		
		System.out.println(" ");
		
		Collections.sort(ids, iCom);
		System.out.println(ids);
		Collections.sort(names, sCom);
		System.out.println(names);
		Collections.sort(salaries, dCom);
		System.out.println(salaries);
		
		System.out.println("###########");
		
		//Comparator
		List<Employee> list= Arrays.asList(new Employee(12,"karthik", 90000), new Employee(41,"pavan", 45000), new Employee(6,"trivek",76000));
		System.out.println(list);

		Comparator<Employee> emps= new Comparator<Employee>() {
			@Override
			public int compare(Employee o1, Employee o2) {
				return Double.compare(o1.getSalary(), o2.getSalary());
			}
		};	
		Collections.sort(list, emps);
		System.out.println(list);
		
		System.out.println("###########");
		
		//Comparable
		List<Student> list1= Arrays.asList(new Student(12,"karthik", 90000), new Student(41,"pavan", 45000), new Student(6,"trivek",76000));
		System.out.println(list1);
		
		Collections.sort(list1);
		System.out.println(list1);
		
	}

}

class Employee {
	private int id;
	private String name;
	private double salary;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	public Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}	
	
}

class Student implements Comparable<Student>{
	
	private int id;
	private String name;
	private Double fee;

	public Student(int id, String name, double fee) {
		super();
		this.id = id;
		this.name = name;
		this.fee = fee;
	}
	
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", fee=" + fee + "]";
	}

	@Override
	public int compareTo(Student o) {
//		return Double.compare(this.fee, o.fee);
		return this.fee.compareTo(o.fee);
//		return this.name.compareTo(o.name);
	}
	
}
