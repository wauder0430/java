package com.test.java;

public class Ex26_While {
	
	public static void main(String[] args) {
		
		// Ex26_While.java
		/*
		  while 문
		  
		  while(조건식) {
		  		코드;
		  }
		  
		  do while 문
		  
		  do
		  {
		  		코드;
		  }
		  while(조건식);
		  
		*/
		
		//m1();
		m2();
	}

	private static void m2() {
		
		int num = 11;
		
		do {
			System.out.println(num);
			num++;
		} while(num <= 10);
		
	}

	private static void m1() {
		
		// 1~10까지 출력
		for(int i=1; i<=10; i++) {
			System.out.println(i);
		}
		int num = 1;
		while(num <= 10) {
			System.out.println(num++);
		}
		
	}
}
