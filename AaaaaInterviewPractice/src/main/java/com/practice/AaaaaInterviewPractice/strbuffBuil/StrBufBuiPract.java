package com.practice.AaaaaInterviewPractice.strbuffBuil;

public class StrBufBuiPract {
	
	public static void main(String[] args) {
		
		String fName="Kishore";
		String sName="Kasim";
		//fName=fName+" "+sName;
		
		System.out.println(fName.concat(sName));
		
		//KishoreKasim- New String Object will be created and refers to fName;
		fName=fName.concat(sName);
		System.out.println(fName);
		
		
		//ArjunReddy
		StringBuffer sbu= new StringBuffer("Arjun");
		System.out.println(sbu.append("Reddy"));
		
		//ViratKohli
		StringBuffer sbl= new StringBuffer("Virat");
		System.out.println(sbl.append("Kohli"));
		
	}

}
