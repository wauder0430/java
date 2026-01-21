package com.test.java.obj;

public class Ex39_This {
	public static void main(String[] args) {
		
		//Ex39_This.java
		
		// c1 > 첫번째 컵 > 절대표현
		Cup c1 = new Cup();
		c1.setColor("black");
		
		Cup c2 = new Cup();
		c2.setColor("white");
		
		Cup c3 = new Cup();
		c3.setColor("yellow");
		
		
		System.out.println(c1.getColor());
		System.out.println(c2.getColor());
		System.out.println(c3.getColor());
	}
}

class Cup {
	
	private String color;
	private int size;
	
	public void setColor(String color) {
		
		// this > (자신)객체 접근 연산자
		
		// this.의 역할 > 나(자기 자신) > 상대표현
		this.color = color;
	}
	
	public String getColor() {
		
		// return color;
		
		// 1. 가독성 높음
		// 2. 코딩 쉬움
		return this.color;
	}
	
}