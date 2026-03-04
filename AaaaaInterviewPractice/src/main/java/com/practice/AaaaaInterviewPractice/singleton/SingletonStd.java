package com.practice.AaaaaInterviewPractice.singleton;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SingletonStd {
	
	//private static instance need to be created
	private static SingletonStd instance;

	//private Constructor need to be created
	public SingletonStd() throws SQLException, ClassNotFoundException {
		super();
	}
	
	//Public static method need to be created
	public static SingletonStd getInstance() throws ClassNotFoundException, SQLException {
		if(instance==null) {
			instance= new SingletonStd();
		}
		return instance;
	}
	
	//Main method
	public static void main(String[] args) throws ClassNotFoundException, SQLException 
	{
		SingletonStd s1= SingletonStd.getInstance();
		SingletonStd s2= SingletonStd.getInstance();
		System.out.println(s1==s2);
	}
	
}
