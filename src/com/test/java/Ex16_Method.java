package com.test.java;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ex16_Method {
	
	// main 메서드
	// - 특수한 메서드
	// 	- 이름이 예약어(main)
	// 	- 개발자 호출(X), 프로그램이 실행되면 자바가 호출하는 메서드
	//	- 프로그램의 시작점(Entry Point)
	// 	- 프로그램의 종착점(End Point)
	
	public static void main(String[] args) throws IOException {
		
		System.out.println("메인메서드");
		//Ex16_Method.java
	
		/*
		 	매서드 인자리스트
		 	- 파라미터(Parameter)
		 	- 매개변수
		 	- 인수
		 	
		 */
		
		// 요구사항] '홍길동'에게 인사를 하는 메서드를 구현하시오.
		// 요구사항] '아무개'에게 인사를 하는 메서드를 구현하시오.
		// 요구사항] '강아지'에게 인사를 하는 메서드를 구현하시오.
		// 요구사항] 대한민국 모든 사람에게 인사를 하는 메서드를 구현하시오.
		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		
//		System.out.print("이름을 입력하세요: ");
//		String name = reader.readLine();
//		hello(name);
//		test(10);
		
		// 요구사항] 두 수를 입력받아 합을 구하는 메서드
//		System.out.print("첫번째 수를 입력하세요: ");
//		int num1 = Integer.parseInt(reader.readLine());
//		System.out.print("두번째 수를 입력하세요: ");
//		int num2 = Integer.parseInt(reader.readLine());
//		sum(num1, num2);
		
//		int age = 26;
//		String name = "홍길동";
//		checkAge(age, name);
		
		// 요구사항] 국어, 영어 수학 성적을 입력받아 총점과 평균을 출력하는 메서드 구현
		System.out.print("국어 점수를 입력하세요: ");
		int kor = Integer.parseInt(reader.readLine());
		System.out.print("영어 점수를 입력하세요: ");
		int eng = Integer.parseInt(reader.readLine());
		System.out.print("수학 점수를 입력하세요: ");
		int math = Integer.parseInt(reader.readLine());
		
		checkScore(kor, eng, math);
	}
	public static void checkScore(int kor, int eng, int math) {
		int sum = kor + eng + math;
		double avg = ((double)sum /3);
		
		System.out.printf("총점: %d점\n평균: %.2f점\n", sum, avg);
	}
	
	public static void checkAge(int age, String name) {
		System.out.printf("%s님은 %s입니다.", name, (age >=18) ? "성인" : "미성년자");
	}
	
	public static void sum(int num1, int num2) {
		System.out.println(num1 + num2);
	}
	
	public static void hello(String name) {
		System.out.printf("%s님 안녕하세요.\n", name);
	}
	
	// 메서드 다형성
	public static void test(int num) {
		System.out.println(num);
		
	}
}
