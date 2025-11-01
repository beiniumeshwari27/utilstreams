package com.codegnan.utilstreams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CustomObjectMechanisms {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Person>persons=Arrays.asList(
				new Person(1,"malli","arjun@gmail.com",27),
				new Person(2,"mani","kumar@gmail.com",22),
				new Person(3,"ravi","kumari@gmail.com",32),
				new Person(4,"manish","sharma@gmail.com",42)
				);
		//collect
		List<Person>ageAbove30=persons.stream().filter(e->e.age>30)
				.collect(Collectors.toList());
		System.out.println("Person with Age above 30:"+ageAbove30);
		
		//collect
		System.out.println("Person names length greater 4 count"
				+persons.stream().filter(p->p.name.length()>4).count());
		//sorted method()
		System.out.println("persons with id in assending order."+
		persons.stream().sorted((e1,e2)->Integer.compare(e1.id,e2.id)).
		collect(Collectors.toList()));
		System.out.println("persons with email in decending order."+
				persons.stream().sorted((p1,p2)->-p1.email.compareTo(p2.email)).
				collect(Collectors.toList()));
		System.out.println("persons with email in decending order in min element"+
				persons.stream().min((p1,p2)->-p1.email.compareTo(p2.email)).get());
		System.out.println("persons with email in decending order in max element"+
				persons.stream().max((p1,p2)->-p1.email.compareTo(p2.email)).get());
		


	}

}
