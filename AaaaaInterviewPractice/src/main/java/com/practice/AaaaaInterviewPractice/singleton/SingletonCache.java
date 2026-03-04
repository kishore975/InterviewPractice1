package com.practice.AaaaaInterviewPractice.singleton;

import java.util.HashMap;
import java.util.Map;

public class SingletonCache {
	
	//Private static instance need to be created
	private static SingletonCache instance;
	private static Map<String, String> cache= new HashMap<String, String>();
	
	//Private constructor need to be created
	private SingletonCache() {
		super();
	}
	
	//Public static method need to be created
	public static SingletonCache getInstance() {
		if(instance==null) {
			instance= new SingletonCache();
		}
		return instance;
	}
	
	public static void putVal(String key, String val) {
		cache.put(key, val);
	}
	
	public String getVal(String key) {
		return cache.get(key);
	}
	
	//Main method
	public static void main(String[] args) {
		SingletonCache s1= SingletonCache.getInstance();
		s1.putVal("name", "kishore");
		SingletonCache s2= SingletonCache.getInstance();
		s2.putVal("tech", "java");
		System.out.println(s1==s2);
		System.out.println(s1.getVal("tech"));
	}

	
	

}
