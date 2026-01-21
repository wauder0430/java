package com.test.java.obj.inheritance;

public class Ex46_Final {
	public static void main(String[] args) {
		
		//Ex46_Final.java
		/*
		 	final 키워드
		 	- 한번 결정하면 바꿀 수 없다.
		 	- 왜? 안정성을 높이기 위해서 
		 	
		 	1. (지역, 멤버)변수 적용
		 		- 의미를 가진 상수
		 		- 초기값
		 		- 식별자는 모두 대문자로 작성
		 		
		 	2. 메서드 적용
		 		- 메서드 재정의 방지
		 		
		 	
		 	3. 클래스 적용
		 		- 클래스 상속을 방지
		*/
		
		// 10 > 데이터, 상수, 리터럴(Literal)
		
		int a = 10;
		final int B = 10; // final 변수, 상수(Constant)
		
		System.out.println(a);
		System.out.println(B);
		a = 20; // 변경 가능
		// The final local variable b cannot be assigned. It must be blank and not using a compound assignment
		//b = 20; // 변경 불가능
		
		
		// final 상수명은 대문자로
		final double PI = 3.14;
		
		User u1 = new User();
		//u1.gender = 1;
		u1.gender = Gender.MALE;
		
		User u2 = new User();
		//u2.gender = 2;
		u2.gender = Gender.FEMALE;
		
		if(u1.gender == Gender.MALE) {
			System.out.println("군대");
		}
		
		Member m1 = new Member();
		m1.gender = Gender.MALE;
		
		FinalParent fp1 = new FinalParent();
		System.out.println(fp1.plus());
		
		// FinalChild fc1 = new FinalChild();
		//System.out.println(fc1.plus());
		
	}
}

class Gender {
	// 열거형 상수
	public final static int MALE = 1;
	public final static int FEMALE = 2;
}

class Member {
	public String name;
	public int age;
	public int gender; 
	
}

class User {
	
	public String name;
	public int age;
	
	// 성별
	//public String gender; // 문자열 > "남자", "여자"
	public int gender; // 숫자 > 남자 1 여자 2
	
	// 분류 체계를 만들때는 final static 변수
//	public final static int MALE = 1;
//	public final static int FEMALE = 2;
}

final class FinalParent {
	// 멤버 변수
	public int a = 10;
	public int b = 20;
	
	// 멤버 메서드 > 원작자 > 오버라이딩 금지!!!
	// - 클래스 상속 안정성 향상
	public final int plus() {
		return a + b;
	}
	
}

// The type FinalChild cannot subclass the final class FinalParent
//class FinalChild extends FinalParent {
	
	// 부모가 의도한 주제는 벗어나지 않는 선에서 재정의
	// Cannot override the final method from FinalParent
	//@Override
//	public int plus() {
//		return a * b;
//	}
//}