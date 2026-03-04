package com.practice.AaaaaInterviewPractice.callbyvalref;

public class CallByValRef {
	
	public static void main(String[] args) {
		
		int x=100;
		System.out.println(x);
		getVal(3000);
		System.out.println(x);
		
		MyObj myobj= new MyObj(21);
		System.out.println(myobj.getValue());
		getObj(myobj);
		System.out.println(myobj.getValue());
		
		
	}
	
	public static void getVal(int x) {
		x=10;
	 }
	 
	 public static void getObj(MyObj myobj) {
		myobj.setValue(20);
	 }
}
class MyObj{
	
	int value=10;

	public MyObj(int value) {
		super();
		this.value = value;
	}

	public int getValue() {
		return value;
	}

	public void setValue(int value) {
		this.value = value;
	}	
	
	
}
