package com.test.java;

public class Ex07_Output {
	
	public static void main(String[] args) {
		
		// Ex07_Output.java
		/*
		 	콘솔 입출력, Console Input Output > IO
		 	- 기본 입력 장치: 키보드
		 	- 기본 출력 장치: 모니터 
		 	
		 	
		 	콘솔 출력
		 	- 클래스.필드.메서드(인자);
		 	
		 	1. System.out.println(값); 	> 줄단위로 출력한다.
		 							   	> 값을 줄력한 뒤 엔터를 친다.
		 	
		 	2. System.out.print(값);	> 값을 출력한 뒤 엔터를 안친다.
		 	
		 	3. System.out.printf(값);	
		 		> 형식 문자
		 			a. %s -> String
		 			b. %d -> Decimal (byte, short, int, long)
		 			c. %f -> Float (float, double)
		 			d. %b -> Boolean
		 			e. %c -> Character
		 							
		 */
//		
//		System.out.println(100);
//		System.out.println(200);
//		System.out.println(300);
//		
//		System.out.print(100);
//		System.out.print(200);
//		System.out.print(300);
		
		// 성적표 출력하기
		String name1 = "홍길동";
		int kor1 = 100;
		int eng1 = 90;
		int math1 = 80;
		
		String name2 = "아무개";
		int kor2 = 95;
		int eng2 = 88;
		int math2 = 79;
		
		System.out.println("=================================");
		System.out.println("\t\s\s🏫성적표🏫");
		System.out.println("=================================");
		System.out.println("[이름]\t[국어]\t[영어]\t[수학]");
//		System.out.print(name1+ "\t\s" + kor1 + "\t\s" + eng1 + "\t\s" + math1 +"\n");
//		System.out.println(name2+ "\t\s" + kor2 + "\t\s" + eng2 + "\t\s" + math2);
		
		System.out.printf("%s\t%4d\t%4d\t%4d\n", name1, kor1, eng1, math1);
		System.out.printf("%s\t%4d\t%4d\t%4d\n", name2, kor2, eng2, math2);

		// printf()
		// - print format
		// - 가독성 높음
		// - 조작성 용이
		
		// 요구사항] "안녕하세요. 홍길동님" > 출력하시오.
		System.out.printf("안녕하세요.%s님\n", name1);
		
		// 요구사항] "안녕하세요. 홍길동님. 안녕히가세요. 홍길동님. 또오세요. 홍길동님.
		System.out.println("안녕하세요. " + name1 + "님. 안녕히 가세요. " + name1 +
				"님. 또오세요. " + name1 + "님.");
		System.out.printf("안녕하세요. %s님. 안녕히 가세요. %s님. 또오세요. %s님.\n", name1, name1,name1);
		
		
		// printf 확장 기능
		// 1. %숫자s %숫자d %숫자f %숫자b %숫자c
		// - 출력할 너비를 지정
		// - 탭문자와 같이 사용
		// - +: 우측 정렬
		// - -: 좌측 정렬
		int num = 123; 
		System.out.printf("[%d]\n", num);
		System.out.printf("[%5d]\n", num);
		System.out.printf("[%-5d]\n", num);
		
		// 2. %.숫자f
		// - 소수점 이하 자릿수 지정
		double num2 = 3.14;
		
		System.out.println(num2);
		System.out.printf("%f\r\n", num2);
		System.out.printf("%.2f\r\n", num2);
		
		// 3. %,d %,f
		// - 숫자 + , 
		// - 자릿수 표기 (천단위 표기 - 3자리)
		int price = 1234567;
		System.out.printf("금액: %d원\n", price);
		System.out.printf("금액: %,d원\n", price);
	
		// 천단위 + 출력너비지정(20자리, 우측) + 소수 이하 자릿수 (2자리)
		double num3 = 1234567.890123;
		System.out.printf("[%f]\n", num3);
		System.out.printf("[%,20.2f]\n", num3);
	}
}
