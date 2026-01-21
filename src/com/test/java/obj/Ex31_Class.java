package com.test.java.obj;

public class Ex31_Class {
	public static void main(String[] args) {
		
		//Ex31_Class.java
		/*
		 	클래스 선언할 때 권장 사항
		 	- 클래스 1개당 파일을 1개 만든다. > 관리용이
		 	
		 	클래스 선언할 때 필수 사항
		 	- 파일의 이름과 클래스의 이름은 반드시 동일해야 한다. > 다르면 컴파일 에러 발생 
		 	- 하나의 파일에 2개 이상의 클래스를 선언한다면...
		 		- 파일 내에 모든 클래스들 중 public 키워드를 가지는 클래스는 유일하다.
		*/
		
		User hong = new User();
		hong.name = "홍길동";
		hong.id = "hong";
		
		Member test = new Member();
		test.name = "아무개";
		test.id = "amu";
		test.email = "asd123@naver.com";
		
	}
}

class User {
	public String name;
	public String id;
}