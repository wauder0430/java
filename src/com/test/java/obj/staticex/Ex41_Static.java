package com.test.java.obj.staticex;

public class Ex41_Static {
	public static void main(String[] args) {
		
		//Ex41_Static
		// 1. 펜을 만드시오
		// 2. 생성된 펜의 개수를 세시오.
		
		// Case 1.
		// - 간단함
		// - Pen 객체와 count간의 관계.. 모호..
//		
//		int count = 0; // 누적 변수
//		Pen p1 = new Pen("Monami 153", "black"); count++;
//		Pen p2 = new Pen("Monami 153", "black"); count++;
//		Pen p3 = new Pen("Monami 153", "black"); count++;
//		System.out.println("펜 개수: " +  count);
		
		
		// Case 2. 
		// - Pen 객체와 count 변수간의 관계 강화
		// - count(객체 변수) > 객체(펜)마다 생성 > count가 개인 데이터(X) > 공용 데이터 필요
//		Pen p1 = new Pen("Monami 153", "black"); 	p1.count++;
//		Pen p2 = new Pen("Monami 153", "black");	p2.count++;
//		Pen p3 = new Pen("Monami 153", "black");	p3.count++;
//		
//		System.out.println("펜 개수: " + p1.count);
//		System.out.println("펜 개수: " + p2.count);
//		System.out.println("펜 개수: " + p3.count);
		
		
		// Case 3.
		// - Pen 객체와 count 변수간의 관계 강화
		// - 개인 데이터와 공용 데이터를 잘 분리시켰다.
		// - count++ 누락 위험!!
//		Pen p1 = new Pen("Monami 153", "black"); Pen.count++;
//		Pen p2 = new Pen("Monami 153", "black"); Pen.count++;	
//		Pen p3 = new Pen("Monami 153", "black"); Pen.count++;
		
//		System.out.println(p1.info());
		
		// Case 4.
		Pen p1 = new Pen("Monami 153", "black"); 
		Pen p2 = new Pen("Monami 153", "black"); 
		Pen p3 = new Pen("Monami 153", "black"); 
		System.out.println("펜 개수: " + Pen.count);
		
	}//main
	
}

// Case 4.
class Pen {
	
	// 멤버 변수
	private String model;
	private String color;
	public static int count; // 누적 변수, 공용 변수 
	
	// 개발자가 생성자를 만들거나 오버로딩한다면 자동생성되지않음 *

	// 객체 생성자 > 객체 변수들을 초기화하는 역할
	public Pen(String model, String color) {
		this.model = model;
		this.color = color;
		Pen.count++;
	}
	static {
		Pen.count = 0;
	}

	public String info() {
		return this.model + ":" + this.color;
	}
	
}


// Case 3.
//class Pen {
//	
//	// 멤버 변수
//	private String model;
//	private String color;
//	
//	// 개발자가 생성자를 만들거나 오버로딩한다면 자동생성되지않음 *
//	
//	// 객체 생성자 > 객체 변수들을 초기화하는 역할
//	public Pen(String model, String color) {
//		this.model = model;
//		this.color = color;
//		
//		//Pen.count = 0;
//	}
//	
//	
//	// 정적 변수
//	public static int count; // 누적 변수, 공용 변수 
//	
//	// 정적 생성자 > 정적 변수를 초기화하는 역할
//	static {
//		Pen.count = 0;
//	}
//
//	
//	public String info() {
//		return this.model + ":" + this.color;
//	}
//	
//}


// Case 2.
//class Pen {
//	
//	private String model;
//	private String color;
//	
//	public int count; // 누적 변수
//	
//
//	
//	// 개발자가 생성자를 만들거나 오버로딩한다면 자동생성되지않음 *
//	
//	public Pen(String model, String color) {
//		this.model = model;
//		this.color = color;
//		this.count = 0;
//	}
//	
//	public String info() {
//		return this.model + ":" + this.color;
//	}
//}