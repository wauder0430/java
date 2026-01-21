package com.test.java;

public class Ex21_Method {
	public static void main(String[] args) {
		
		// Ex21_Method.java
		
		/*
		 	재귀 메서드, Recursive Method
		 	- 재귀 구조를 가지는 메서드
		 	- 자기가 자기를 호출하는 메서드
		 	- 어렵다 > 머릿속으로 상상하기 힘들다.
		 	- 트리 구조(자료 구조) > 탐색에 사용
		 	
		 	
		 */
		//m2();
		
		//m1();
		// 4! = 4 X 3 X 2 X 1 = 24
		// 요구사항] 펙토리얼 메서드를 구현하시오.
		int n = 10;
		int result = factorial(n);
		
		System.out.printf("%d! = %d\n", n, result);
	}
	
	public static int factorial(int n) {
		return (n!=1) ? n * factorial(n-1) : 1;
	}
	
	public static void m1() {
		System.out.println("m1");
		m1();
	}
	
	public static void m2() {
		System.out.println("m2");
		m1();
	}
}
