package com.practice.AaaaaInterviewPractice.singleton;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SingletonDb {
	
	//Private static instance need to be created
	private static SingletonDb instance;
	private static Connection connection;

	//Private constructor need to be created
	public SingletonDb() throws ClassNotFoundException, SQLException {
		super();
		Class.forName("com.mysql.cj.jdbc.Driver");
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/kishdb", "root", "Mysql@#$975");	
	}
	
	//Public static method need to be created
	public static SingletonDb getInstance() throws ClassNotFoundException, SQLException {
		if(instance==null) {
			instance= new SingletonDb();
		}
		return instance;
	}
	
	public Connection getConnection() {
		return connection;
	}
	
	//Main method
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		SingletonDb s1= SingletonDb.getInstance();
		SingletonDb s2= SingletonDb.getInstance();
		System.out.println(s1==s2);
		Connection c1=s1.getConnection();
		Connection c2=s2.getConnection();
		System.out.println(c1==c2);
		
	}	
	
	
}
