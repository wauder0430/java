package com.test.java;

public class Ex03_Variable {

	public static void main(String[] args) {
		
		/* 자료형 
		 	자료형 + 변수
		 	
		 	변수, Variable
		 	- 변하는 수(숫자X, 값(데이터))
		 	- 개발자가 명령어를 사용해서 메모리에 할당받은 공간
		 	
		 	상수, Constant
		 	- 변하지 않는 수
		 	
		 	1. 변수 생성하기, 선언하기
		 	- 자료형 변수명;
		  
		  	2. 변수 초기화
		  	- 변수명 = 값;
		  	- =(대입, 할당 연산자)
		  	
		  	3. 변수 사용(호출)
		  	- 출력, 연산, 조건, 기록, 전송 등..
		  	- 변수명을 쓰고자 하는 위치에 표현
		  	
		  	4. 변수 치환
		  	- 변수명 = 값;
		 */
		
		// 변수 생성
		byte kor;
		
		// 변수 초기화
		kor = 100;
		
		// 변수 호출 + 값 출력
		System.out.println(kor);
		
		// 정정 기간
		kor = 97; // 덮어쓰기
		System.out.println(kor);
		
		// 영어 점수
		byte eng;
		eng = 95;
		System.out.println(eng);
		
		// 수학 점수
		byte a;
		a = 90;
		System.out.println(a);
		
		// 과학점수 
		// 코드 재사용(****)
		byte sci = 80; // 선언 + 초기화 
		
		// 문장(Statement)
		// - 명령어 1줄의 끝 ; 문장종결자
		System.out.println(sci);
		
		// 변수 만들 때 규칙 (+ 앞으로 무언가의 식별자를 만들 때)
		// 1. 영문자 + 숫자 + '_'를 사용한다.
		// 2. 숫자로 시작 불가능
		// 3. 예약어(키워드) 사용 불가능
	
		// 그룹 선언
		byte b1, b2; 
		
		// 지도 > 좌표(x,y)
		byte x; // 우리집 x좌표
		byte y; // 우리집 y좌표
		
		byte x2, y2; // 친구집 x,y 좌표
		
		byte x3,	// 친구집 x좌표 
			 y3;	// 친구집 y좌표
		
		byte m = 100;
		
		// ***************************** 에러 메시지 보기(정독)
		// The local variable m may not have been initialized
		// 변수는 초기화를 하지 않으면 호출 불가능
		System.out.println(m);

		// Duplicate local variable m 
		// 동일한 이름의 변수는 2개 이상 존재할 수 없다.
		//byte m;
		//m = 100;
		
//		 식별자 명명법 패턴
//		 1. 헝가리언 표기법
//		 	- 식별자를 만들 때 식별자의 접두어로 자료형을 표시하는 방법
//			- 사용) 인터페이스 명
		byte age;
		byte byteAge;
		byte bAge;
		byte byte_age;
//		 2. 파스칼 표기법
//			- 식별자의 첫문자를 대문자 표기 + 나머지 문자는 소문자
//			- 합성어 > 각 단어의 첫문자를 대문자 표기
//			- 사용) 클래스명
		byte weight;
		byte Weight;
		byte MyWeight;
//		 3. 캐멀 표기법
//			- 식별자의 첫문자를 소문자 표기 + 나머지 문자는 소문자
//			- 합성어 > 나머지 단어의 첫문자를 대문자 표기
//			- 사용) 메서드명, 변수명
		byte myHeight;
//		 4. 스네이크 표기법
//			- 전부 소문자로 표기
//			- 합성어 > 각 단어를 ' _ ' 로 연결
		byte my_height;
//		 5. 케밥 표기법
//			- 전부 소문자로 표기
//			- 합성어 > 각 단어를 '-'로 연결 
//			- 자바에서는 사용불가
//			- 사용) HTML, CSS

	}

}
