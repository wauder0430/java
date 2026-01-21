package com.test.java;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ex09_BufferedReader {
	public static void main(String[] args) throws IOException {
		
		// Ex09_BufferedReader.java
		
		// BufferedReader 클래스
		// - 문자 단위 입력 도구
		
		// 요구사항] 사용자로부터 문자 1개를 입력 > 출력
		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
//		
//		System.out.print("입력해주세요: ");
//		int code = System.in.read();
	
//		
//		System.out.println(code);
//		System.out.printf("%c\n", code);
		
		// - A(65) Z(90)
		// - a(97) z(122)
		// - 0(48) 9(57) 
		// - \r(13) \n(10) \s(32) \t(9)
		// - 가(44032)~힣(55203)
		
		// - reader.read();	문자 1개를 읽어온다.
		// - reader.readLine();	문장을 읽어온다.(엔터를 만나기 전까지)
		
//		String code = reader.readLine();
//		int num = Integer.parseInt(code);
//		System.out.println(num);
		
		// - Integer.parseInt("10") > 10	*****
		// - Byte.parseByte("10") > 10
		// - Long.parseLong("10") > 10
		// - Short.parseShort("10") > 10
		// - Float.parseFloat("3.14") > 3.14
		// - Double.parseDouble("3.14")		*****
		// - Boolean.parseBoolean("true")
	
		System.out.print("첫번째 숫자: ");
		int input1 = Integer.parseInt(reader.readLine()); // "10" > 10
	
		System.out.print("두번째 숫자: ");
		int input2 = Integer.parseInt(reader.readLine()); // "20" > 20

		
		int mul = input1 * input2;
		System.out.printf("%d * %d = %d\n", input1, input2, mul );
		System.out.println();
		
	}
}
