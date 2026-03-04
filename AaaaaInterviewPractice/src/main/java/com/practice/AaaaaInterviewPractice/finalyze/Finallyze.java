package com.practice.AaaaaInterviewPractice.finalyze;

//final class Finallyze {
class Finallyze {
	
	public static void main(String[] args) {
		
		final int x= 10;
		System.out.println(x);
		/* X can't be changed, since we declare it as final
		x=x+10;
		*/
		System.out.println(x);
		
	}
	
	final void doTest() {
		System.out.println("This is a void method in Finallyze");
	}

}

/*doTest method can't be overriden by the Subclass(One), since we declare it as final
class One extends Finallyze{
	
	@Override
	public void doTest() {
		
	}
}*/


/*Finallyze class can't be a Subclass, since we declare it as final
class One extends Finallyze{
	
}*/