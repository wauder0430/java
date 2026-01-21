package com.test.java;

import java.io.IOException;

public class Ex08_Input {
	public static void main(String[] args) throws IOException {
		
		
		/*
		 콘솔입력
		 1. System.in.read();
		 	-System.out.print();
		 
		 2. BufferedReader 클래스
		 
		 3. Scanner 클래스
		 */
		
		// 요구사항] 사용자에게 문자 1개를 입력받아 화면에 출력하시오.
		
		// 제어의 흐름
		// 1. 입력 안내 메시지 출력
		System.out.print("문자 입력: "); //Label
		// 2. 키보드 입력
		//모든 입력값을 숫자로 받습니다.
		int input = System.in.read();	// 블럭 > 입력 대기 중
		// 3. 문자를 화면에 출력
		System.out.println(input);
//		System.out.printf("%d\n", input);
//		System.out.printf("%c\n", input);

		
		// abc
		input = System.in.read();
		System.out.println(input);
		
		input = System.in.read();
		System.out.println(input);
		
		input = System.in.read();
		System.out.println(input);
		
		input = System.in.read();
		System.out.println(input);
		
	}
}
