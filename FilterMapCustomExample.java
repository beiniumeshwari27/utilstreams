package com.codegnan.utilstreams;

import java.util.Arrays;
import java.util.List;

public class FilterMapCustomExample {

	public static void main(String[] args) {
		List<Employee>employees=Arrays.asList(
				new Employee(101,"Ravi",55000,"IT"),
				new Employee(102,"Priya",35000,"HR"),
				new Employee(103,"Arjun",60000,"Finance"),
				new Employee(104,"Deepa",42000,"IT"),
				new Employee(105,"Anil",28000,"Admin")
				);
		//filter
		//1.print all employees having salary greater than 40000.
		System.out.println("Print employees salary is greater than 40000");
		employees.stream().filter(e->e.salary>40000).forEach(System.out::println);
		//2.print all employee whose belongings to IT department.
		System.out.println("print the employee IT department");
		employees.stream().filter(e->e.department.equalsIgnoreCase("It")).forEach(System.out::println);
		//3.print employee whose name start with A.
		System.out.println("Names start with A");
		employees.stream().filter(e->e.name.startsWith("A")).forEach(System.out::println);
		
		//4.Employee not from HR department.
		System.out.println("print the employee HR department");
		employees.stream().filter(e->e.department.equalsIgnoreCase("HR")).forEach(System.out::println);
		
		//map
		//1.display only employee names.
		System.out.println("employee names");
		employees.stream().map(e->e.name).forEach(System.out::println);
		//2.print names in upper case.
		System.out.println("employee in upper case");
		employees.stream().map(e->e.name.toUpperCase()).forEach(System.out::println);
		//3.print salary adding 10% increment.
		System.out.println("employee 10%  bonus");
		employees.stream().map(e1->e1.salary*1.10).forEach(System.out::println);
		//4.create message name works in department
		System.out.println("Employees ");
		employees.stream().map(e->e.name+"works in"+e.department+"department").forEach(System.out::println);
		

	}

}
