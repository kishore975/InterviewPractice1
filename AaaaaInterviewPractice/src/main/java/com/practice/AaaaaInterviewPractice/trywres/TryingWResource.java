package com.practice.AaaaaInterviewPractice.trywres;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TryingWResource {
	
	public static void main(String[] args) throws IOException {
		
		FileReader fr= new FileReader("C:\\Users\\Admin\\eclipse-workspace\\AaaaaInterviewPractice\\Dir1\\File1");
		
		//Try-With-Resources
		try (BufferedReader br = new BufferedReader(fr)) {
			String line= br.readLine();
			while(line!=null) {
				System.out.println(line);
				line=br.readLine();
			}
		}catch(IOException e) {
			System.out.println(e.getMessage());
		}
		
	}

}
