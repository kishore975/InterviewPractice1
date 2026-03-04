package com.practice.AaaaaInterviewPractice.collecting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
import java.util.Vector;

public class Collectioning {
	
	public static void main(String[] args) 
	{
		//List Allows Duplicates, Nulls and Maintains Insertion Order
		List<Integer> ids= new ArrayList();
		ids.add(12);
		ids.add(92);
		ids.add(92);
		ids.add(null);
		ids.add(87);
		System.out.println("@@@@@ "+ids);
		System.out.println("@@@@@ ");
		for(Integer x: ids) {
			System.out.println(x);
		}
		System.out.println("@@@@@ "+ids.get(0));
		ids.add(2, 10000);
		System.out.println("@@@@@ "+ids);
		
		Vector<String> names= new Vector();
		names.add("one");
		names.add("two");
		names.add(null);
		names.add("three");
		System.out.println(names);
		System.out.println(names.size());
		names.add("seven");
		names.add("eight");
		names.add("nine");
		names.add("ten");
		System.out.println(names.size());
		System.out.println(names.capacity());
		names.add("eight");
		names.add("nine");
		names.add("ten");
		System.out.println(names.capacity());
		
		Stack<String> v= new Stack<String>();
		v.push(null);
		v.push("one");
		v.push("two");
		v.push("three");
		v.push("four");
		v.push("five");
		v.push("six");
		v.push("seven");
		System.out.println(v);
		v.pop();
		System.out.println(v);
		System.out.println(v.peek());
		System.out.println(v.search("two"));
		
		System.out.println(v.get(5));
		
		
		

		
	}

}
