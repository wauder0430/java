package com.test.java;

public class Ex17_Method {
	public static void main(String[] args) {
		// Ex17_Method.java
		
		// 메서드 반환타입
		
		m1();
		System.out.println(m2());
		int result = m2();
		System.out.println(result);
		System.out.println(m3(m2()));
		
	} // Main
	
	public static void m1() {
		System.out.println("m1");
	}
	
	public static int m2() {
		System.out.println("m2");
		
		// return문
		// - return 값(상수/변수);
		// - 현재 메서드를 호출한 곳으로 값을 돌려준다.
		// - 현재 메서드를 중지한다.
		return 122*124; // 반환값
	}
	
	public static String m3(int num) {
		return num > 0 ? "양수" : "양수아님";
	}
}
