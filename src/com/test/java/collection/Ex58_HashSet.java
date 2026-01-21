package com.test.java.collection;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;

public class Ex58_HashSet {
	public static void main(String[] args) {
		
		// Ex58_HashSet.java
		/*
		 	1. List
		 	- 순서가 있는 집합
		 	- 첨자(방번호) + 유일
		 	- 값 중복을 허용
		 	
		 	2. Map
		 	- 순서가 없는 집합
		 	- 키(방이름) + 유일
		 	- 값 중복을 허용
		 	
		 	3. Set
		 	- 순서가 없는 집합
		 	- 방을 구분하는 식별자가 없다. (번호X, 이름X) > 방을 구분할 수 없다.
		 	- 값 중복을 허용 안함(*****)
		 	
		*/
		
		//m1();
		//m2();
		//m3();
		m4();
	}

	private static void m4() {
		
		// User 배열
		HashSet<User> group = new HashSet<User>();
		
		group.add(new User("홍길동",20));
		group.add(new User("아무개",22));
		group.add(new User("홍길동",20));
		group.add(new User("테스트",25));
		
		System.out.println(group);
	
	}

	private static void m3() {
		
		int a1 = 10;
		int a2 = 20;
		int a3 = 10;
		
//		System.out.println(a1 == a2);
//		System.out.println(a1 == a3);
		
		User u1 = new User("홍길동", 20);
		User u2 = new User("아무개", 22);
		User u3 = new User("홍길동", 20);
		User u4 = u1;
		
		// u1과 u3 > 동일인? 동명이인?
		System.out.println(u1.equals(u2));
		System.out.println(u1.equals(u3));
		System.out.println(u1.equals(u4));
		System.out.println();
		
		// 사전 확인
		System.out.println(u1.hashCode());
		System.out.println(u2.hashCode());
		System.out.println(u3.hashCode());
		System.out.println(u4.hashCode());
		
	}

	private static void m2() {
		
		// 로또 번호
		Random rnd = new Random();
		
		// Case 1. ArrayList
		ArrayList<Integer> lotto = new ArrayList<Integer>();
//		for(int i=0; i<6; i++) {
//			int n = rnd.nextInt(45) + 1;
//			if(lotto.contains(n)) {
//				i--;
//			} else {
//				lotto.add(n);
//			}
//		}
		while(lotto.size() < 6) {
			int n = rnd.nextInt(45) + 1;
			
			if(!lotto.contains(n)) {
				lotto.add(n);
			}
		}
		
		System.out.println(lotto);
		
		// Case 2. HashSet
		HashSet<Integer> lotto2 = new HashSet<Integer>();
		
		while(lotto2.size()<6) {
			int n = rnd.nextInt(45) + 1;
			lotto2.add(n);
		}
		
		System.out.println(lotto2);
	}

	private static void m1() {
		
		HashSet<String> set = new HashSet<String>();
		
		// 1.요소 추가
		set.add("사과");
		set.add("딸기");
		set.add("딸기"); // false 반환
		set.add("바나나");
		
		System.out.println(set); // 확인 용도 + 개발자만
		
		// 2. 요소 개수
		System.out.println(set.size());
		
		// Iterable 인터페이스의 구현체
		// 1. 향상된 for문 사용 가능
		// 2. Iterator의 대상 가능
		
		// 3. 요소 읽기
		// - 방 식별 불가능 > 원하는 방만 접근 불가능
		// - 전용 읽기 도구 제공 (*****) > Iterator
		for(String item : set) {
			System.out.println(item);
		}
		
		// 전진 커서(cursor) == 이터레이터
		Iterator<String> iter = set.iterator();
		System.out.println(iter.hasNext()); // 다음 요소가 있나요?
		System.out.println(iter.next());	// 한칸 전진 + 데이터 읽기
	
		System.out.println(iter.hasNext());
		System.out.println(iter.next());
		
		System.out.println(iter.hasNext());
		System.out.println(iter.next());
		
		System.out.println(iter.hasNext());
		
		
		// 처음부터 다시 읽고 싶다...
		System.out.println(set);
		iter = set.iterator(); // 다시 만들기(유일한 초기화 방법)
		
		while(iter.hasNext()) {
			System.out.println(iter.next());
		}
	}
}

class User {
	
	private String name;
	private int age;
	
	public User(String name, int age) {
		this.setName(name);
		this.setAge(age);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
	
	public String toString() {
		return String.format("%s(%d)\n", this.getName(), this.getAge());
	}
	
	// 값이 동일한 객체를 진짜 같은 객체로 취급하게 하려면..
	// 1. hashCode() 재정의
	// 2. equals() 재정의
	@Override
	public int hashCode() {
//		System.out.println("홍길동: " + "홍길동".hashCode());
//		System.out.println("홍길동: " + "홍길동".hashCode());
		
		// 이름과 나이가 동일하면 > 같은 해시코드를 반환
		return (this.getName() + this.getAge()).hashCode();
	}
	
	@Override
	public boolean equals(Object obj) {
		//User u2 = (User)obj;
		
//		return this.getName().equals(u2.getName()) && this.getAge() == u2.getAge();
		
		return this.hashCode() == obj.hashCode();
	}
}