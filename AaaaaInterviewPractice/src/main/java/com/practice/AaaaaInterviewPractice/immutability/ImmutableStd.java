package com.practice.AaaaaInterviewPractice.immutability;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//Declare the class as final
final class ImmutableStd {
	
	//Declare the fields as private and final
	private final int id;
	private final String name;
	private final List<String> techs;
	
	//Declare them inside the constructor and Don't Expose the internal mutable references
	public ImmutableStd(int id, String name, List<String> techs) {
		super();
		this.id = id;
		this.name = name;
		this.techs = new ArrayList<String>(techs);
	}
	
	//Don't use setter methods
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public List<String> getTechs() {
		return techs;
	}

	@Override
	public String toString() {
		return "ImmutableStd [id=" + id + ", name=" + name + ", techs=" + techs + "]";
	}	
	
	public static void main(String[] args) {
		
		List<String> tech=Arrays.asList("Java","Sql");
		
		ImmutableStd obj= new ImmutableStd(101, "kishore", tech);
		
		System.out.println(obj);
		
	}
	

}
