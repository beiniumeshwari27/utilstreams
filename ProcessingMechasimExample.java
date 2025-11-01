package com.codegnan.utilstreams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ProcessingMechasimExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>numbers=Arrays.asList(5,-10,25,3,15,25,18,40,23,1,10);
		List<String>names=Arrays.asList("Ravi","Priya","Arjun","Deepu","Anil","Bhavana","Kirshna","vijay");
		//collect
		List<Integer>evenNums=numbers.stream()
				.filter(i->i%2==0)
				.collect(Collectors.toList());
		System.out.println("Even Numbers:"+evenNums);
		//collect the name length is more than 4
		//collect the names containing the v.
		List<String>name4=names.stream().filter(name->name.length()>4)
				.collect(Collectors.toList());
		List<String>containV=names.stream().filter(name->name.toLowerCase().contains("v"))
				.collect(Collectors.toList());
		System.out.println(containV);
		//count examples
		System.out.println("Odd NUmbres Count:"+numbers.stream().
				filter(i->i%2!=0).count());
		System.out.println("Names with start a Count:"+names.stream().
				filter(name->name.startsWith("A")).count());
		//sorted()examples
		System.out.println("Numbers in assending order"
				+numbers.stream().sorted((i1,i2)->i1.compareTo(i2)).collect(Collectors.toList()));
		System.out.println("Numbers in decending order"
				+numbers.stream().sorted((i1,i2)->-i1.compareTo(i2)).collect(Collectors.toList()));
		System.out.println("Names in assending order"
				+names.stream().sorted((i1,i2)->i1.compareTo(i2)).collect(Collectors.toList()));
		System.out.println("Names in decending order"
				+names.stream().sorted((i1,i2)->-i1.compareTo(i2)).collect(Collectors.toList()));
		System.out.println("min element in names:"
				+names.stream().min((s1,s2)->-s1.compareTo(s2)).get());
		System.out.println("max element in names:"
				+names.stream().max((s1,s2)->-s1.compareTo(s2)).get());
		//toArray()method
		Integer[]evenArr=numbers.stream().filter(n->n%2==0).toArray(Integer[]::new);
		System.out.println("Even Numbers Array:"+Arrays.toString(evenArr));
		//Stream.of()method.
		Stream.of("Mango","Apple","Banana").filter(n->n.length()%2==0)
		.forEach(n->System.out.println(n));

	}

}
