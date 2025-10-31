package com.codegnan.utilstreams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class FilterMapExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>numbers=Arrays.asList(10,25,30,45,50,75,100,22,37);
		List<String>names=Arrays.asList("ravi","priya","arjun","deepa","anil","bhavana");
		//1.number greater than 40,
		System.out.println("Number greater than 40");
		numbers.stream().filter(n->n>40).forEach(System.out::println);
		//2.names starting with a,
		System.out.println("Names start with A");
		names.stream().filter(name->name.startsWith("A")).forEach(System.out::println);
		
		//3.print name length greater than 4.
		System.out.println("names leght");
		names.stream().filter(name->name.length()>4).forEach(System.out::println);
		//4.numbers divisible by 5
		System.out.println("number divisiable by 5");
		numbers.stream().filter(n->n%5==0).forEach(System.out::println);
		
		//map
		//1.multiply each number by 2
		System.out.println("Multiply each number by 2");
		numbers.stream().map(i->i*2).forEach(System.out::println);
		//2.convert all the names in uppercase.
		System.out.println("names in upper case");
		names.stream().map(name->name.toUpperCase()).forEach(System.out::println);
		//3.find the length of each name
		System.out.println("each string length");
		names.stream().map(name->"Hello"+name+"!").forEach(System.out::println);
		//4.print welcome message
		System.out.println("welcome message");
		names.stream().map(name->"Hello"+name+"!").forEach(System.out::println);
		
		

	}

}
