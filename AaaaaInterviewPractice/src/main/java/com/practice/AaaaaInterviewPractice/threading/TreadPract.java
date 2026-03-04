package com.practice.AaaaaInterviewPractice.threading;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

public class TreadPract {
	
	private int k=0;
	private static volatile int value=11;
	private static AtomicInteger val= new AtomicInteger(0);
	
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		
		TreadPract treadPract= new TreadPract();
		
		//#############################################################Extending Thread Class
		One one= new One();
		one.start();
		
		one.sleep(3000);
		
		//#############################################################Implementing Runnable Interface
		Two t = new Two();
		Thread two= new Thread(t);
		two.start();
		
		two.sleep(3000);
		
		//#############################################################Direct Thread Class
		Thread thread1= new Thread() {
			@Override
			public void run() {
				for(int i=11; i<=15; i++)
					System.out.println("Direct Thread Class - "+i);		
			}
		};
		thread1.start();
		thread1.sleep(3000);
		
		//#############################################################Lambda Thread Class
		Thread thread2= new Thread(() -> {
				for(int i=16; i<=20; i++)
					System.out.println("Lambda Thread Class - "+i);		
			
		});
		thread2.start();
		thread2.sleep(3000);

		//#############################################################Direct Runnable Interface
		Runnable runna1= new Runnable() {
			@Override
			public void run() {
				for(int i=21; i<=25; i++)
					System.out.println("Direct Runnable Interface - "+i);	
			}
		};
		Thread thread3= new Thread(runna1);
		thread3.start();
		thread3.sleep(3000);
		
		//#############################################################Lambda Runnable Interface
	    Runnable runna2= (() -> {
		  for(int i=26; i<=30; i++)
			System.out.println("Lambda Runnable Interface - "+i);	
	    });
	    Thread thread4= new Thread(runna2);
	    thread4.start();
	    thread4.sleep(3000);
	    
	    //#############################################################ExecutorService- Callable
	  	ExecutorService executor= Executors.newFixedThreadPool(value);
	  	
//	  	Callable<Integer> c= new Callable<Integer>() {
//			@Override
//			public Integer call() throws Exception {
//				return null;
//			}
//		};
	  	Callable<Integer> task= () -> {
	  			int x=0;
	  			for(int i=1; i<=5; i++)
	  				x=x+i;
	  				return x;
	  	};
	  	
	  	Future<Integer> future= executor.submit(task);
	  	int y=future.get();
	  	System.out.println("ExecutorService-Callable - "+y);
	  	
	  	
		
	  //#############################################################Thread Testing -Synchronized	  	
		Runnable runnable1= new Runnable() {
			@Override
			public void run() {
				for(int i=1; i<=50; i++)
					try {
						treadPract.incremnent();
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
			}
		};
		Thread tr1= new Thread(runnable1);
		tr1.start();
		Runnable runnable2= new Runnable() {
			@Override
			public void run() {
				for(int i=1; i<=50; i++)
					try {
						treadPract.incremnent();
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
			}
		};
		Thread tr2= new Thread(runnable2);
		tr2.start();
		Runnable runnable3= new Runnable() {
			@Override
			public void run() {
				for(int i=1; i<=50; i++)
					try {
						treadPract.incremnent();
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
			}
		};
		Thread tr3= new Thread(runnable3);
		tr3.start();
		Runnable runnable4= new Runnable() {
			@Override
			public void run() {
				for(int i=1; i<=50; i++)
					try {
						treadPract.incremnent();
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
			}
		};
		Thread tr4= new Thread(runnable4);
		tr4.start();
		Runnable runnable5= new Runnable() {
			@Override
			public void run() {
				for(int i=1; i<=50; i++)
					try {
						treadPract.incremnent();
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
			}
		};
		Thread tr5= new Thread(runnable5);
		tr5.start();
		Runnable runnable6= new Runnable() {
			@Override
			public void run() {
				for(int i=1; i<=50; i++)
					try {
						treadPract.incremnent();
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
			}
		};
		Thread tr6= new Thread(runnable6);
		tr6.start();
		Runnable runnable7= new Runnable() {
			@Override
			public void run() {
				for(int i=1; i<=50; i++)
					try {
						treadPract.incremnent();
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
			}
		};
		Thread tr7= new Thread(runnable7);
		tr7.start();
		Runnable runnable8= new Runnable() {
			@Override
			public void run() {
				for(int i=1; i<=50; i++)
					try {
						treadPract.incremnent();
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
			}
		};
		Thread tr8= new Thread(runnable8);
		tr8.start();
		
		tr1.join();
		tr2.join();
		tr3.join();
		tr4.join();
		tr5.join();
		tr6.join();
		tr7.join();
		tr8.join();
		
		System.out.println("Thread Testing-Synchronized - "+treadPract.getCount());
		
		
		//#############################################################Thread Testing -Volatile
		Thread th1= new Thread(() -> {
		   value= 21;
		});
		Thread th2= new Thread(() -> {
			   value= 31;
			});
		Thread th3= new Thread(() -> {
			   value= 41;
			});
		Runnable rn1= () -> {
			value= 51;
			System.out.println(value);
		};
//		th1.start();
//		th1.join();
//		th2.start();
//		th2.join();
//		th3.start();
//		th3.join();
//		Thread rt1= new Thread(rn1);
//		rt1.start();
//		rt1.join();
		
		th1.start();
		th2.start();
		th3.start();
		Thread rt2= new Thread(rn1);
		rt2.start();
		th1.join();
		th2.join();
		th3.join();
		rt2.join();
		
		
		//#############################################################Thread Testing -Atomic
		Thread td1= new Thread(() -> {
			for(int i=1; i<=1000; i++)
				val.incrementAndGet();
		});
		td1.start();
		Thread td2= new Thread(() -> {
			for(int i=1; i<=1000; i++)
				val.incrementAndGet();
		});
		td2.start();
		
		td1.join();
		td2.join();
		System.out.println(val.get());
		
		
	}
	
	public synchronized void incremnent() throws InterruptedException{
		k++;
		Thread.sleep(20);
	}
	
	public int getCount(){
		return k;
	}
	
}

class One extends Thread{
	
	@Override
	public void run() {
		for(int i=1; i<=5; i++)
		System.out.println("Extending Thread Class - "+i);
	}
	
}

class Two implements Runnable{

	@Override
	public void run() {
		for(int i=6; i<=10; i++)
		System.out.println("Implementing Runnable Interface - "+i);
	}
	
}
