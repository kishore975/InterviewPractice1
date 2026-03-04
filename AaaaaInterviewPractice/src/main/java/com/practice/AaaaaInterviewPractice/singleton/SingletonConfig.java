package com.practice.AaaaaInterviewPractice.singleton;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class SingletonConfig {
	
	//Private static instance need to be created
	private static SingletonConfig instance;
	private static Properties props= new Properties();
	
	//Private constructor need to be created
	private SingletonConfig() throws IOException {
		super();
		InputStream input= getClass().getClassLoader().getResourceAsStream("Application.properties");
		if(input!=null) {
		props.load(input);
		}
	}
	
	//Public static need to be created
	public static SingletonConfig getInstance() throws IOException {
		if(instance== null) {
			instance= new SingletonConfig();
		}
		return instance;
	}
	
	public String getProps(String key) {
		return props.getProperty(key);
	}
	
	//Main method
	public static void main(String[] args) throws IOException {
		SingletonConfig s1= SingletonConfig.getInstance();
		SingletonConfig s2= SingletonConfig.getInstance();
		System.out.println(s1==s2);
		String n=s1.getProps("name");
		String t=s2.getProps("tech");
		System.out.println(n+" : "+t);
		
	}
	
	

}
