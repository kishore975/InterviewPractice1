package com.practice.AaaaaInterviewPractice.throwsable;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ThrowsablePract {
	
	public static void main(String[] args) throws FileNotFoundException, IOException 
	{
		doVote(15);
		
		try (FileReader fr1 = new FileReader("C:\\Users\\Admin\\eclipse-workspace\\AaaaaInterviewPractice\\Dir1\\File1")) {
			int x=fr1.read();
			while(x!=-1) {
				System.out.print((char)x);
				x=fr1.read();
			}
		}
		
	}
	
	public static void doVote(int age) {
		try{
			if(age>=18) {
				System.out.println("Eligible to Vote.");
			}else {
				throw new IllegalArgumentException("Not Eligible to Vote.");
			}
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
			
	}

}

/*Throwable
public class MyException extends Throwable {
    public MyException(String msg) {
        super(msg);
    }
}*/
