package com.test.java;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Ex61_RegEx {
	public static void main(String[] args) {
		
		// Ex61_RegEx.java
		/*
		  	정규 표현식, Regular Expression
		  	- 정규식
		  	- 자바(X) > 독립된 표현식 
		  	- "특정 패턴"을 가지는 문자열을 검색하는 도구
		  	
		  	정규 표현식 요소 > 문법
		  	
		  	1. x
		  		- x는 임의의 문자 1개
		  		ex) a > a 
		  		ex) abc > abc 
		  		ex) 홍길동 > 홍길동
		  	2. . 
		  		- 임의의 문자 1개(와일드 카드, wildcard)
		  		ex) . > 문자 1개
		  		ex) .. > 문자 2개
		  		ex) a.c > a(문자1개)c > abc, acc, adc, a가c, a1c ...
		  		ex) a..c > abcc, acdc, aegc ...
		  	3. 출현 횟수
		  		- 바로 앞의 문자(집합)의 출현 횟수를 표현
		  		3.1 생략
		  			- 바로 앞의 문자(집합)의 출현 횟수가 생략O, 중복O
		  			- 출현 횟수: 1
		  			ex) bc > abc, bc,   abbc, acb, adbc, abccde, aaaaaaaabc, aaabc

		  		3.2 ?
		  			- 바로 앞의 문자(집합)의 출현 횟수가 생략0, 중복X
		  			- 출현 횟수: 0~1
		  			ex) a?bc > abc, bc,   abbc, acb, adbc, abccde
		  			ex) 홍?길동 > 안녕~ 길동아~ 네 이름이 홍길동이지?  
		  			ex) 홍길?동 > 안녕~ 길동아~ 네 이름이 홍길동이지? 홍동
		  			ex) 홍길동? > 안녕~ 길동아~ 네 이름이 홍길동이지? 홍길
		  			ex) (자바)?코드 > 자바코드가 있습니다. 그런데 그 코드에 에러가 있어요. 자코드
		  			
		  		3.3 +
		  			- 바로 앞의 문자(집합)의 출현 횟수가 생략X, 중복O
		  			- 출현 횟수: 1~무한대
		  			ex) a+bc > abc, bc,   abbc, acb, adbc, abccde, aaaaaaaabc, aaabc
		  			ex) 홍+길동 > 안녕~ 길동아~ 네 이름이 홍길동이지?  
		  			ex) (자바)+코드 > 자바코드가 있습니다. 그런데 그 코드에 에러가 있어요. 자코드
		  			
		  		
		  		3.4 *
		  			- 바로 앞의 문자(집합)의 출현 횟수가 생략O, 중복O
		  			- 출현 횟수: 0~무한대
		  			ex) a*bc > abc, bc,   abbc, acb, adbc, abccde, aaaaaaaabc, aaabc
		  			ex) 홍*길동 > 안녕~ 길동아~ 네 이름이 홍길동이지?  
		  			ex) (자바)*코드 > 자바코드가 있습니다. 그런데 그 코드에 에러가 있어요. 자코드
		  	
		  	4. 선택, Choice
		  		- [] 안에 문자 중 1개를 선택
		  		
		  		4.1 [값]
		  			ex) [012] > 제 나이는 12살입니다. 제 동생은 11살이에요. 제 키는 160cm입니다. 몸무게는 51kg 입니다.
		  			ex) [나생은] > 제 나이는 12살입니다. 제 동생은 11살이에요. 제 키는 160cm입니다. 몸무게는 51kg 입니다.
		  			ex) [홍김최정박]+길동 > 홍길동, 아무개, 하하하, 김길동, 최길동, 정길동, 박길동, 길동, 홍정길동, 홍홍길동
		  			ex) 연속된 숫자: [0123456789]+
		  			ex) 짝수만: [0123456789]*[02468]
		  			
		  			ex) 주민등록번호 > 	990115-1234567
		  							  	020910-3456789
		  				[0123456789][0123456789][0123456789][0123456789][0123456789][0123456789]-[0123456789][0123456789][0123456789][0123456789][0123456789][0123456789][0123456789]
		  			
		  			ex) 전화번호 > 	010-1234-5678
		  							010-567-9876
		  							010-1251-1424
		  							010-1241-4124
		  							011-1241-1241
		  							016-1243-7623
		  							019-4212-3125
		  				01[0169]-[0123456789][0123456789][0123456789][0123456789]?-[0123456789][0123456789][0123456789][0123456789]
		  			
		  			ex) 영어 소문자 단어 > [abcdefghijklmnopqrstuvwxyz]+
		  			ex) 영어 대문자 단어 > [ABCDEFGHIJKLMNOPQRSTUVWXYZ]+
		  			
		  			ex) 영어 단어 > [abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ]+
		  			
		  			ex) 한글 > [가각감....] 11,172자
		  			*** [] 에서 연속된 문자(코드)를 간단하게 표현하는 방법
		  			ex) 숫자 > [0123456789] > [0-9]
		  			ex) 숫자 > [0123789] > [0-37-9]
		  			ex) 영어 > [a-zA-Z] [A-z](X)
		  			ex) 한글 > [가-힣]+ [ㄱ-ㅎㅏ-ㅣ]
		  			ㅏㅔㅐㅑㅇㄴㄻ
		  			ex) 주민등록번호 [0-9][0-9][0-9][0-9][0-9][0-9]-[0-9][0-9][0-9][0-9][0-9][0-9][0-9]
		  			ex) 식별자로 적합한 문자로만 구성된 단어
		  				- 영어 + 숫자 + _ 
		  				- 숫자 시작(X)
		  				[A-Za-z_][0-9A-Za-z_]+
		  				hong, hong123, hong_1234, _test, 123hong
		  			
		  		4.2 [^값]
		  			- 4.1의 부정형
		  			- 나열된 값을 빼고 나머지 검색
		  			ex) [0-9]+
		  			ex) [^0-9]+ 
		  			
	  		5. 출현 횟수
	  			- 바로 앞의 문자(집합)의 출현 횟수를 표현
	  			- (생략, ?, +, *) > 더 세밀한 패턴 지정이 가능하게
	  			
	  			5.1 {n}
	  				- n: 출현 횟수
	  				ex) a{1}bc > ab, bc, abc, ac, abbc, abcc, aabc, aaabc
	  				ex) a{2}bc > ab, bc, abc, ac, abbc, abcc, aabc, aaabc
	  				ex) a{3}bc > ab, bc, abc, ac, abbc, abcc, aabc, aaabc
	  				
	  			5.2 {n,m}
	  				- n: 최소 출현 횟수
	  				- m: 최대 출현 횟수
	  				ex) a{1,3}bc > ab, bc, abc, ac, abbc, abcc, aabc, aaabc
	  				ex) a{0,1}bc == a?bc
	  				
	  			5.3 {n,}
	  				- n: 최소 출현 횟수
	  				- m 생략: 무한대
	  				ex) a{1,}bc == a+bc
	  				ex) a{0,}bc == a*bc
	  				
	  		ex) 주민등록번호 
	  			[0-9]{6}-[0-9]{7}
	  			
	  		ex) 전화번호 
	  			010-[0-9]{3,4}-[0-9]{4}
	  		
	  		ex) 홍씨? 이름(1~5)
	  			홍[가-힝]{1,5}
	  			
	  		6. 처음과 끝 
	  			- 입력 컨트롤 or 입력값 등을 대상으로 사용
	  			
	  			6.1 ^
	  				- 뒤의 표현으로 반드시 시작
	  				ex) ^홍[가-힣]{2,3} > 홍길동, 홍길철수, 홍순희, 홍아지
	  				- str.startsWith("홍")
	  				
	  			6.2 $ 
	  				- 앞의 표현으로 반드시 끝
	  				- str.endsWith("동")
	  				
	  		7. 줄임표현
	  			
	  			7.1 \d, \D
	  				- Digital(숫자)
	  				- [0-9] == \d
	  				- [^0-9] == \D

	  				ex) \d{6} - \d{7}
	  				
	  			7.2 \w, \W
	  				- Word > 영어대소문자 + 숫자 + _
	  				ex) [A-Za-z0-9_]{2,5}
	  				ex) \w{2,5}
	  				
	  				ex [^A-Za-z0-9_]{2,5} == \W{2,5}
	  			
	  			7.3 \s, \S
	  				- 공백 문자(스페이스, 엔터, 탭)
	  				ex) \s+
	  				ex) \S+
	  		
	  		정규식 생성 > 쉬움
	  		내가 원하는 패턴? > 쉬움 ~ 어려움
	  		
	  		이메일
	  		- 아이디 @ 도메인 
	  		- 아이디 > 어떤 패턴?
	  		- 도메인 > 어떤 패턴?
	  		
	  		test@gmail.com
	  		test.aaa22@gmail.com
	  		_aaa+bbb@naver.com
	  		asdf215@daum.net 	
		  				
		  	[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,} ***
		*/
		
		//m1();
		//m2();
		//m3();
		//m4();
		m5();
		
	}

	private static void m5() {
		
		String txt = "출석 체크합니다. 홍길동~ 김길동~ 박길동~ 최길동~ 이길동~ 남궁길동~ 남길동~ 궁길동~ 길동~";
		
		// 요구사항] 모든 길동이 찾기!!
		// - 성: 홍, 김, 박, 최, 이, 남궁, 남, 궁
		//String regex = "(홍|김|박|최|이|남궁)+길동";
		String regex = "([가-힣]+)길동";
		Pattern p1 = Pattern.compile(regex);
		Matcher m1 = p1.matcher(txt);
		
		while(m1.find()) {
			System.out.println("결과: " + m1.group());
			System.out.println("성: " + m1.group(1));
		}
		
	}

	private static void m4() {
		
		// String txt = "문자열";
		
		// Text Block > JDK 15부터
		String txt = """
					발을 바깥쪽으로 벌리면서 절뚝이며 걸어가는 등 네 살 아들의 걸음걸이가 점점 이상해진다고 느낀 부모가 아이를 병원에 데려갔다. 의사는 수개월간 아이의 증상을 '바이러스 감염, 절뚝 거리는 건 관심을 끌려는 연기, 꾀병'으로 판단했다. 그러던 끝에 아이는 결국 '척추 결핵'으로 진단받았다는 사연이 전해졌다.

영국 매체 미러의 등 보도에 따르면 웨스트미들랜즈 코번트리에 거주하는 메건 웨스트는 아들 엘리엇의 증상이 처음 나타난 시점을 2024년 12월로 기억한다. 아이는 걷고 뛸 때 엉덩이를 좌우로 흔들었고, 무릎이 안쪽으로 모이고 절뚝거리면서도 팔을 과도하게 휘두르는 독특한 보행 양상을 보였다.

메건은 여러 차례 일반의를 찾았지만 askjfiw2012@naver.com 처음에는 엘리엇의 증상이 바이러스 감염 때문이라는 설명을 들었다. 여동생이 태어나 부모의 관심이 분산된 데 대한 질투 때문에 일부러 이상하게 걷는 것이라는 판단도 내려졌다. 독특해진 걸음걸이가 연기와 꾀병으로 일축된 것이다. 체중 감소로 병원에 데려갔을 때도 "아빠를 닮아 마른 체형일 뿐"이라는 평가를 받았고, 다리 힘이 약해 보인다고 호소해도 신경학적 이상이 없다는 말만 돌아왔다.

상황이 급변한 것은 아이가 "다리가 말을 듣지 않는다"고 직접 표현한 뒤 응급실을 찾았을 때였다. X선 검사 결과, 폐에 석회화된 림프절이 확인됐고 이는 과거 결핵 감염의 흔적으로 해석됐다. 동시에 척추 뼈를 침범한 결핵 병변이 발견되면서, 엘리엇의 이상 보행과 신경학적 증상은 척추 결핵 때문이었던 것으로 드러났다.

엘리엇은 진단 후 수술과 함께 장기간의 고용량 항생제 치료를 시작했다. igjs_r3@daum.net현재는 회복 단계에 있지만, 장거리 보행은 제한돼 있으며 또래 아이들처럼 자유로운 일상 활동은 어려운 상태다. 척추에 형성된 결핵 종괴가 충분히 줄어들지 않을 경우, 추가 수술 가능성도 남아 있어 추적 CT 검사가 예정돼 있다.

메건은 의료진을 전적으로 비난하지는 않는다고 밝혔다. 소아 결핵, 특히 척추 결핵은 증상이 비특이적이고 발생 빈도가 낮아 진단이 쉽지 않다는 점을 이해한다는 것이다. 다만 반복되는 증상과 부모의 우려가 보다 종합적으로 고려됐더라면, 진단 시점을 앞당길 수 있었을 것이라는 아쉬움은 남는다고 말했다.
kingigh@gmail.com
그는 "부모는 아이의 변화를 가장 먼저 알아차리는 사람"이라며, "아이들은 관심을 끌기 위해 오랫동안 증상을 꾸며내지 않는다. 이상하다고 느껴질 때는 끝까지 질문하고 확인해야 한다"고 당부했다.
					"""; // 마지막 쌍따옴표의 탭만큼 없는걸로 처리
		//System.out.println(txt);
		
		// 이메일 추출하기
		String regex ="([A-Za-z0-9+_.-]+)@([A-Za-z0-9.-]+\\.[A-Za-z]{2,})";
		
		Pattern p1 = Pattern.compile(regex);
		Matcher m1 = p1.matcher(txt);
		while(m1.find()) {
			System.out.println(m1.group());
			System.out.println("아이디: " + m1.group(1));
			System.out.println("도메인: " + m1.group(2));
			System.out.println();
			
		}
	}

	private static void m3() {
		
		// 자바
		// 1. 여러 메서드가 인자로 정규식을 지원
		// 2. 정규식 객체 > 사용
		
		// 정규식 클래스
		String txt = "안녕하세요. 홍길동입니다. 제 연락처는 010-1234-5678입니다. 혹시 이 번호로 연락이 "
				+ "안되면 010-5678-1234로 연락주세요. 긴급시에 011-5532-1523으로 연락주세요.";
		
		// txt 안에 전화번호가 있는지?
		String regex = "([0-9]{2,3})-([0-9]{3,4})-([0-9]{4})";
		
		// 정규 표현식 객체
		Pattern p1 = Pattern.compile(regex); // 검색 도구
		
		// 검색
		Matcher m1 = p1.matcher(txt);	// 검색 결과
		
		// 결과 확인
		//System.out.println(m1.find());
		
//		if(m1.find()) {
//			System.out.println("전화번호를 발견했습니다.");
//		} else {
//			System.out.println("전화번호가 없습니다.");
//		}
		
//		System.out.println(m1.find());	// 첫번째 전화번호
//		System.out.println(m1.find());	// 두번째 전화번호
//		System.out.println(m1.find());	// 세번째 전화번호
		
		// 전화번호 몇 개?
//		int count = 0;
//		
//		while(m1.find()) {
//			count++;
//		}
//		
//		System.out.println("전화번호 총 개수: " + count + "개");
		
		// 전화번호 추출
		while(m1.find()) {
			System.out.println("[전화번호 발견]");
			System.out.println("전화번호: " + m1.group(0));
			System.out.println("통신사: " + m1.group(1));
			System.out.println("앞자리: " + m1.group(2));
			System.out.println("뒷자리: " + m1.group(3));
		}
		
	}  

	private static void m2() {
		
		String names = "홍길동 아무개,,강아지,고양이.병아리";
		
		String[] list = names.split("[,\\.\\s]+");
		String fix = "";
		
		for(String name : list) {
			System.out.println(name);
		}
		System.out.println("종료");
		
	}

	private static void m1() {
		
		// 자바
		// 1. 여러 메서드가 인자로 정규식을 지원
		// 2. 정규식 객체 > 사용
		
		// 게시판 글쓰기 > 개인정보(전화번호) 마스킹
		String txt = "안녕하세요. 홍길동입니다. 제 연락처는 010-1234-5678입니다. 혹시 이 번호로 연락이 "
				+ "안되면 010-5678-1234로 연락주세요. 010.5678.1234 010*5678*1234";
		
		System.out.println(
				txt.replaceAll("010-[0-9]{3,4}-[0-9]{3,4}", "XXX-XXXX-XXXX")
				   .replaceAll("010\\.[0-9]{3,4}\\.[0-9]{3,4}", "XXX-XXXX-XXXX")
				);
	}
}
