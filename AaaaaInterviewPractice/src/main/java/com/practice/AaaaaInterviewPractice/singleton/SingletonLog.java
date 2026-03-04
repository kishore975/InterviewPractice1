package com.practice.AaaaaInterviewPractice.singleton;

public class SingletonLog {
	
	//Private static instance need to be created
	private static SingletonLog instance;
	
	//Private Constructor need to be created
	private SingletonLog() {
		super();
	}
	
	//Public static need to be created
	public static SingletonLog getInstance() {
		if(instance== null) {
			instance=new SingletonLog();
		}
		return instance;
	}
	
	public void getLogMsg(String msg) {
		System.out.println(msg);
	}
	
	//Main method
	public static void main(String[] args) {
		SingletonLog s1= SingletonLog.getInstance();
		SingletonLog s2= SingletonLog.getInstance();
		System.out.println(s1==s2);
		s1.getLogMsg("Hello");
		s2.getLogMsg("Hi Hey");
		
		
	}

}
