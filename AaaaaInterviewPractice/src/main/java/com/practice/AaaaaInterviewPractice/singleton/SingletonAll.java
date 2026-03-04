package com.practice.AaaaaInterviewPractice.singleton;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class SingletonAll {
	
	//Private static method need to be created
	private static SingletonAll instance;
	private static Connection connection;
	private static Properties props= new Properties();
	private static final Map<Integer, String> cache= new HashMap<Integer, String>();
	
	//private Constructor need to be created
	private SingletonAll() throws ClassNotFoundException, SQLException, IOException {
		super();
		Class.forName("com.mysql.cj.jdbc.Driver");
		DriverManager.getConnection("jdbc:mysql://localhost:3306/kishdb", "root", "Mysql@#$975");
		
		InputStream input= getClass().getClassLoader().getResourceAsStream("DevApplication.properties");
		if(input!=null) {
			props.load(input);
		}
	}

	//public static method need to be created to return that instance
	public static SingletonAll getInstanace() throws ClassNotFoundException, SQLException, IOException {
		if(instance==null) {
			instance= new SingletonAll();
		}
		return instance;
	}
	
	//Logging Part
	public void logMsg(String msg) {
		System.out.println(msg);
	}
	
	//Database Connection
	public Connection connection() {
		return connection;
	}
	
	//Configuration Part
	public String getProps(String key) {
		return props.getProperty(key);
	}
	
	//Caching
	public static void putDeatils(int key, String value) {
		cache.put(key, value);
	}
	public String getDeatils(int key) {
		return cache.get(key);
	}

	
	//Main Method
	public static void main(String[] args) throws ClassNotFoundException, SQLException, IOException {
		SingletonAll s1= SingletonAll.getInstanace();
		SingletonAll s2= SingletonAll.getInstanace();
		System.out.println(s1==s2);
		
		//Logging Part
		s1.logMsg("Hi");
		s2.logMsg("Hello");
		
		//Database Connection
		Connection con1=s1.connection();
		Connection con2=s2.connection();
		System.out.println(con1==con2);
		
		//Configuration Part
		System.out.println(s1.getProps("1"));
		System.out.println(s2.getProps("2"));
		
		//Caching
		s1.putDeatils(101, "java");
		s2.putDeatils(102, "python");
		
		System.out.println(s1.getDeatils(102));
		System.out.println(s2.getDeatils(101));
		
	}

}
