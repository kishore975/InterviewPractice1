package com.practice.AaaaaInterviewPractice.constenum;

public class ConstEnum {
	
	private static final int NUM_OF_USERS=100;
	private static final String APPLICATION_NAME="My_App";
	
	private ConstEnum() {
		super();
	}
	
	public static void main(String[] args) {
		
		System.out.println(ConstEnum.NUM_OF_USERS);
		System.out.println(ConstEnum.APPLICATION_NAME);
		OrderStatus od= OrderStatus.Dispatch;
		System.out.println(od.Dispatch);
		System.out.println(od.getCode());
		
	}
	
}

enum OrderStatus{
	Ordered(101),
	Dispatch(201),
	Shipped(301),
	Delivered(401);
	
	private final int code;

	private OrderStatus(int code) {
		this.code = code;
	}
	
	public int getCode() {
		return code;
	}
	
}
