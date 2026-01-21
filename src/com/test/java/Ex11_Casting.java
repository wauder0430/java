package com.test.java;

public class Ex11_Casting {
	public static void main(String[] args) {
		
		// Ex11_Casting.java
		/*
		 	형변환, 자료형 변환 
		 	- casting, promotion 등...
		 	- 하나의 자료형을 다른 자료형으로 변환하는 작업
		 	- 하나의 자료형을 가진 데이터를 > 다른 자료형을 가진 데이터로 바꾸기
		 	- int > double
		 	- float > short
		 	- 숫자끼리만 가능
		 	
		 	1. 암시적 형변환, 자동 형변환, promotion
		 		- 큰형 = 작은형
		 	2. 명시적 형변환, 강제 형변환, casting
		 		- 적은형 = 큰형
		 		- 상황에 달라진다.
		 		- 책임을 개발자 전가
		 		
		 		- 오버플로우(Overflow), 언더플로우(Underflow)
		*/
		
		// 대입 연산자
		// Lvalue(변수) = Rvalue(상수, 변수)
		// ***** Lvalue와 Rvalue의 자료형은 반드시 같아야 한다. 
		
		byte b1;
		short s1; 
		
		b1 = 100;
		s1 = (short)b1; // (자료형)값: 형변환 연산자 
		
		byte b2;
		short s2; 
		
		s2 = 120;
		b2 = (byte)s2;
		System.out.println(b2);
		
		// 국민은행 > 계좌
		int m1; // 대치동
		long m2; // 역삼동
		
		m2 = 3000000000L; // 30억 계좌
		// 계좌 이체 
		m1 = (int)m2;
		System.out.printf("이체결과 : %,d원\n", m1);
		
	}
}
