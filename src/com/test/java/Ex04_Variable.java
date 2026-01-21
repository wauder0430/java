package com.test.java;

public class Ex04_Variable {

	public static void main(String[] args) {
		
		// Ex04_variable.java
		
		// 자료형(8가지) + 변수 생성하기
		
		// 정수 
		byte b1;
		b1 = 100; // 100 -> 정수형 상수 , 정수형 리터럴(literal) 
		
		// Type mismatch: cannot convert from int to byte
		// b1 = -1234;
		
		/*
		 * Wrapper 클래스 , 유틸리티 클래스
		 * - byte > Byte 클래스
		 * - short > Short 클래스
		 * - int > Integer 클래스
		 * - long > Long 클래스
		 * - float > Float 클래스
		 * - double > Double 클래스
		 * - boolean > Boolean 클래스
		 * - char > Character 클래스
		 */
		System.out.println(Byte.MAX_VALUE);
		
		short s1;
		s1 = Short.MAX_VALUE;
		System.out.println(s1);
		
		int n1;
		n1 = Integer.MAX_VALUE;
		int n2 = 1_000_000_000;
		System.out.println(n1);
		System.out.println(n2);
		
		long l1;
		l1 = 3000000000L; //컴파일러에게 알려주기
		System.out.println(l1);
		System.out.println(Long.MAX_VALUE);
		
		// CPU가 한번에 가져오는 크기의 정수 -> int라고 부르자
		// *** 정수형 리터럴(100)은 무조건 int이다.
		b1 = 100;
		s1 = 100; // - 두번째 100의 자료형?
		n1 = 100;
		l1 = 100;
		
		
		// 실수형
		// *** 실수형 리터럴은 무조건 double이다.
		float f1;
		f1 = 123.123456789123456789123456789123456789F;
		
		double d1;
		d1 = 123.123456789123456789123456789123456789D;
		System.out.println(f1);
		System.out.println(d1);
		
		f1= 123456789012345678901234567890123456789F;
		d1= 123456789012345678901234567890123456789D;
		System.out.println(f1); //1.2345679E38
		System.out.println(d1); //1.2345678901234568E38

		// 문자형 
		char c1;
		c1 = 'a';
		
		char c2 = '홍';
		char c3 = '길';
		char c4 = '동';
		
		// 논리형
		boolean flag;
		flag = true;
		flag = false;
		
		System.out.println(flag);
		
		// 추가 자료형
		// String, 문자열
		// 문자열 > 문자들이 열을 지어 있는 형태 > 문자 집합 > char 값들을 모아놓은 것
		
		// 홍길동
		// String 클래스
		String name;
		name = "홍길동";
		
		name = ""; // 빈 문자열, Empty String > 초기화 용도
		c4 = '\0'; // 빈문자(X)
		
		// 주민등록번호 
		// ex) 991230
		/*int jumin = 991230;
		System.out.println(jumin);
		
		jumin = 030701;
		System.out.println(jumin);
		*/
		
		String jumin = "030701";
		System.out.println(jumin);
		
		// 자바 기수법
		System.out.println(10);		// 10진수
		System.out.println(010);	// 8진수
		System.out.println(0x10); 	// 16진수
		System.out.println(0b10);		// 2진수
		
		d1 = 1200;
		d1 = 1.2e+3;
		d1 = 0.012;
		d1 = 1.2e-2;
	}

}
